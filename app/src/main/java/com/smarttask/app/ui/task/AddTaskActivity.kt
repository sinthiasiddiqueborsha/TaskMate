package com.smarttask.app.ui.task

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.databinding.ActivityAddTaskBinding
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCategoryChips()
        setupDateTimePickers()
        setupSaveButton()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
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

    private fun setupDateTimePickers() {
        binding.btnPickDueDate.setOnClickListener {
            val dateSetListener = DatePickerDialog.OnDateSetListener { _, year, month, dayOfMonth ->
                selectedCalendar.set(Calendar.YEAR, year)
                selectedCalendar.set(Calendar.MONTH, month)
                selectedCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                isDateSet = true
                updateDateTimePreview()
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
            visibility = android.view.View.VISIBLE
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

            if (title.isBlank()) {
                binding.etTitle.error = "Please enter a task title"
                return@setOnClickListener
            }

            val dueAt = if (isDateSet) selectedCalendar.timeInMillis else null

            viewModel.insertTask(
                title = title,
                note = note,
                priority = priority,
                dueAt = dueAt,
                category = category,
                estimatedMinutes = estimatedMinutes
            )

            Toast.makeText(this, "Task created successfully", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
