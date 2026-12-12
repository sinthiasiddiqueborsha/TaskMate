package com.smarttask.app.ui.task

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.databinding.ActivityAddTaskBinding
import com.smarttask.app.ui.calendar.CalendarActivity
import com.smarttask.app.ui.location.LocationPickerActivity
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import com.smarttask.app.util.SmartPriorityHelper
import com.smarttask.app.util.SmartScheduler
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AddTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddTaskBinding

    private val viewModel: TaskViewModel by viewModels {
        val app = application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
    }

    private val selectedCalendar: Calendar = Calendar.getInstance()
    private var isDateSet = false

    private var selectedLocationName: String? = null
    private var selectedLat: Double? = null
    private var selectedLng: Double? = null

    private val speechResultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val spokenText = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
            if (!spokenText.isNullOrBlank()) {
                binding.etTitle.setText(spokenText)
                checkSmartPrioritySuggestion()
            }
        }
    }

    private val locationPickerLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK && result.data != null) {
            val name = result.data?.getStringExtra(LocationPickerActivity.EXTRA_LOCATION_NAME)
            val lat = result.data?.getDoubleExtra(LocationPickerActivity.EXTRA_LATITUDE, 0.0)
            val lng = result.data?.getDoubleExtra(LocationPickerActivity.EXTRA_LONGITUDE, 0.0)

            if (!name.isNullOrBlank()) {
                selectedLocationName = name
                selectedLat = lat
                selectedLng = lng
                binding.chipLocationPreview.text = "📍 $name"
                binding.chipLocationPreview.visibility = View.VISIBLE
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupValidation()
        setupCategoryChips()
        setupQuickDateChips()
        setupDateTimePickers()
        setupLocationPicker()
        setupSaveButton()
        checkPreFilledCalendarDate()
    }

    private fun checkPreFilledCalendarDate() {
        val selectedDateMillis = intent.getLongExtra(CalendarActivity.EXTRA_SELECTED_DATE_MILLIS, -1L)
        if (selectedDateMillis != -1L) {
            selectedCalendar.timeInMillis = selectedDateMillis
            isDateSet = true
            updateDateTimePreview()
            checkSmartPrioritySuggestion()
        }
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupLocationPicker() {
        binding.btnSelectLocation.setOnClickListener {
            val intent = Intent(this, LocationPickerActivity::class.java)
            locationPickerLauncher.launch(intent)
        }
    }

    private fun setupValidation() {
        binding.tilTitle.setEndIconOnClickListener {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak task title...")
            }
            try {
                speechResultLauncher.launch(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "Voice input not supported", Toast.LENGTH_SHORT).show()
            }
        }

        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (!binding.etTitle.text.isNullOrBlank()) {
                    binding.tilTitle.error = null
                }
                checkSmartPrioritySuggestion()
            }
            override fun afterTextChanged(s: Editable?) {}
        }
        binding.etTitle.addTextChangedListener(textWatcher)
        binding.etNote.addTextChangedListener(textWatcher)
    }

    private fun checkSmartPrioritySuggestion() {
        val title = binding.etTitle.text?.toString() ?: ""
        val note = binding.etNote.text?.toString()
        val dueAt = if (isDateSet) selectedCalendar.timeInMillis else null

        val recommendation = SmartPriorityHelper.calculateSuggestedPriority(title, note, dueAt)
        if (recommendation != null) {
            binding.chipSmartPrioritySuggestion.text = "Suggested: ${recommendation.label} (${recommendation.reason}) — Apply"
            binding.chipSmartPrioritySuggestion.visibility = View.VISIBLE
            binding.chipSmartPrioritySuggestion.setOnClickListener {
                when (recommendation.priority) {
                    TaskEntity.PRIORITY_HIGH -> binding.rbPriorityHigh.isChecked = true
                    TaskEntity.PRIORITY_LOW -> binding.rbPriorityLow.isChecked = true
                    else -> binding.rbPriorityMedium.isChecked = true
                }
                binding.chipSmartPrioritySuggestion.visibility = View.GONE
                Toast.makeText(this, "Applied ${recommendation.label}", Toast.LENGTH_SHORT).show()
            }
        } else {
            binding.chipSmartPrioritySuggestion.visibility = View.GONE
        }
    }

    private fun setupCategoryChips() {
        binding.chipGroupCategories.setOnCheckedStateChangeListener { _, checkedIds ->
            if (checkedIds.isNotEmpty()) {
                val chip = binding.chipGroupCategories.findViewById<com.google.android.material.chip.Chip>(checkedIds.first())
                chip?.let {
                    binding.etCategory.setText(it.text)
                }
            }
        }
    }

    private fun setupQuickDateChips() {
        binding.chipGroupQuickDates.setOnCheckedStateChangeListener { _, checkedIds ->
            if (checkedIds.isEmpty()) return@setOnCheckedStateChangeListener
            val now = Calendar.getInstance()
            when (checkedIds.first()) {
                R.id.chipDateToday -> {
                    selectedCalendar.timeInMillis = now.timeInMillis
                    selectedCalendar.set(Calendar.HOUR_OF_DAY, 17)
                    selectedCalendar.set(Calendar.MINUTE, 0)
                    isDateSet = true
                    updateDateTimePreview()
                }
                R.id.chipDateTomorrow -> {
                    selectedCalendar.timeInMillis = now.timeInMillis
                    selectedCalendar.add(Calendar.DAY_OF_YEAR, 1)
                    selectedCalendar.set(Calendar.HOUR_OF_DAY, 9)
                    selectedCalendar.set(Calendar.MINUTE, 0)
                    isDateSet = true
                    updateDateTimePreview()
                }
                R.id.chipDateNextWeek -> {
                    selectedCalendar.timeInMillis = now.timeInMillis
                    selectedCalendar.add(Calendar.DAY_OF_YEAR, 7)
                    selectedCalendar.set(Calendar.HOUR_OF_DAY, 9)
                    selectedCalendar.set(Calendar.MINUTE, 0)
                    isDateSet = true
                    updateDateTimePreview()
                }
            }
            checkSmartPrioritySuggestion()
        }
    }

    private fun setupDateTimePickers() {
        binding.btnSuggestBestTime.setOnClickListener {
            val suggestedTime = SmartScheduler.suggestOptimalTimeForNewTask()
            selectedCalendar.timeInMillis = suggestedTime
            isDateSet = true
            updateDateTimePreview()
            checkSmartPrioritySuggestion()
            Toast.makeText(this, "Suggested optimal time applied!", Toast.LENGTH_SHORT).show()
        }

        binding.btnPickDueDate.setOnClickListener {
            val dateSetListener = DatePickerDialog.OnDateSetListener { _, year, month, dayOfMonth ->
                selectedCalendar.set(Calendar.YEAR, year)
                selectedCalendar.set(Calendar.MONTH, month)
                selectedCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                isDateSet = true
                updateDateTimePreview()
                checkSmartPrioritySuggestion()
            }
            DatePickerDialog(
                this,
                dateSetListener,
                selectedCalendar.get(Calendar.YEAR),
                selectedCalendar.get(Calendar.MONTH),
                selectedCalendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        binding.btnPickDueTime.setOnClickListener {
            val timeSetListener = TimePickerDialog.OnTimeSetListener { _, hourOfDay, minute ->
                selectedCalendar.set(Calendar.HOUR_OF_DAY, hourOfDay)
                selectedCalendar.set(Calendar.MINUTE, minute)
                isDateSet = true
                updateDateTimePreview()
                checkSmartPrioritySuggestion()
            }
            TimePickerDialog(
                this,
                timeSetListener,
                selectedCalendar.get(Calendar.HOUR_OF_DAY),
                selectedCalendar.get(Calendar.MINUTE),
                false
            ).show()
        }
    }

    private fun updateDateTimePreview() {
        val format = SimpleDateFormat("MMM dd, yyyy 'at' hh:mm a", Locale.getDefault())
        binding.tvSelectedDateTime.apply {
            text = "Due: ${format.format(selectedCalendar.time)}"
            visibility = View.VISIBLE
        }
    }

    private fun setupSaveButton() {
        binding.btnSaveTask.setOnClickListener {
            val title = binding.etTitle.text?.toString() ?: ""
            val note = binding.etNote.text?.toString()
            val category = binding.etCategory.text?.toString()
            val estimatedMinutesStr = binding.etEstimatedMinutes.text?.toString()
            val estimatedMinutes = estimatedMinutesStr?.toIntOrNull() ?: 25

            val priority = when (binding.rgPriority.checkedRadioButtonId) {
                R.id.rbPriorityLow -> TaskEntity.PRIORITY_LOW
                R.id.rbPriorityHigh -> TaskEntity.PRIORITY_HIGH
                else -> TaskEntity.PRIORITY_MEDIUM
            }

            val recurrenceType = when (binding.chipGroupRepeat.checkedChipId) {
                R.id.chipRepeatDaily -> TaskEntity.RECURRENCE_DAILY
                R.id.chipRepeatWeekly -> TaskEntity.RECURRENCE_WEEKLY
                R.id.chipRepeatMonthly -> TaskEntity.RECURRENCE_MONTHLY
                else -> TaskEntity.RECURRENCE_NONE
            }

            val leadMins = binding.etAlarmLeadMins.text?.toString()?.toIntOrNull() ?: 15
            val repeatMins = binding.etAlarmRepeatMins.text?.toString()?.toIntOrNull() ?: 5
            val snoozeMins = binding.etSnoozeMins.text?.toString()?.toIntOrNull() ?: 15

            if (title.isBlank()) {
                binding.tilTitle.error = "Task title is required"
                binding.etTitle.requestFocus()
                return@setOnClickListener
            }

            val dueAt = if (isDateSet) selectedCalendar.timeInMillis else null

            viewModel.insertTask(
                title = title,
                note = note,
                priority = priority,
                dueAt = dueAt,
                category = category,
                estimatedMinutes = estimatedMinutes,
                recurrenceType = recurrenceType,
                alarmLeadMins = leadMins,
                alarmRepeatIntervalMins = repeatMins,
                alarmSnoozeMins = snoozeMins,
                locationName = selectedLocationName,
                latitude = selectedLat,
                longitude = selectedLng
            )

            Toast.makeText(this, "Task created successfully with Location!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
