package com.smarttask.app.ui.focus

import android.os.Build
import android.os.Bundle
import android.os.CountDownTimer
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.databinding.ActivityFocusBinding
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import com.smarttask.app.util.StreakManager
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Locale

class FocusActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFocusBinding

    private val viewModel: TaskViewModel by viewModels {
        val app = application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
    }

    private var countDownTimer: CountDownTimer? = null
    private var isTimerRunning = false
    private var totalTimeMillis: Long = 25 * 60 * 1000L
    private var timeRemainingMillis: Long = totalTimeMillis
    private var pendingTaskList: List<TaskEntity> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFocusBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupPresetChips()
        setupListeners()
        observePendingTasks()
        updateTimerDisplay()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupPresetChips() {
        binding.chipGroupTimerPresets.setOnCheckedStateChangeListener { _, checkedIds ->
            if (checkedIds.isEmpty()) return@setOnCheckedStateChangeListener
            stopTimer()
            totalTimeMillis = when (checkedIds.first()) {
                R.id.chipPreset5 -> 5 * 60 * 1000L
                R.id.chipPreset15 -> 15 * 60 * 1000L
                else -> 25 * 60 * 1000L
            }
            timeRemainingMillis = totalTimeMillis
            updateTimerDisplay()
        }
    }

    private fun setupListeners() {
        binding.btnStartPauseTimer.setOnClickListener {
            if (isTimerRunning) {
                pauseTimer()
            } else {
                startTimer()
            }
        }

        binding.btnResetTimer.setOnClickListener {
            stopTimer()
            timeRemainingMillis = totalTimeMillis
            updateTimerDisplay()
        }

        binding.btnCompleteLinkedTask.setOnClickListener {
            val position = binding.spinnerTasks.selectedItemPosition
            if (position in pendingTaskList.indices) {
                val selectedTask = pendingTaskList[position]
                viewModel.toggleTaskDone(selectedTask)
                StreakManager.recordTaskCompletion(this)
                Toast.makeText(this, "Linked task completed! 🎉", Toast.LENGTH_SHORT).show()
                binding.btnCompleteLinkedTask.visibility = View.GONE
            }
        }
    }

    private fun observePendingTasks() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.todoTasks.collectLatest { tasks ->
                    pendingTaskList = tasks
                    val taskTitles = tasks.map { it.title }.ifEmpty { listOf("No pending tasks (General Focus)") }
                    val adapter = ArrayAdapter(this@FocusActivity, android.R.layout.simple_spinner_item, taskTitles)
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                    binding.spinnerTasks.adapter = adapter
                }
            }
        }
    }

    private fun startTimer() {
        countDownTimer = object : CountDownTimer(timeRemainingMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeRemainingMillis = millisUntilFinished
                updateTimerDisplay()
            }

            override fun onFinish() {
                isTimerRunning = false
                timeRemainingMillis = 0
                updateTimerDisplay()
                binding.btnStartPauseTimer.text = "Start Focus"
                binding.tvTimerStatus.text = "Session Completed! 🎉"

                triggerVibration()

                val focusMinutes = (totalTimeMillis / (60 * 1000L)).toInt()
                StreakManager.addFocusMinutes(this@FocusActivity, focusMinutes)

                if (pendingTaskList.isNotEmpty()) {
                    binding.btnCompleteLinkedTask.visibility = View.VISIBLE
                }
            }
        }.start()

        isTimerRunning = true
        binding.btnStartPauseTimer.text = "Pause"
        binding.tvTimerStatus.text = "Focusing..."
    }

    private fun pauseTimer() {
        countDownTimer?.cancel()
        isTimerRunning = false
        binding.btnStartPauseTimer.text = "Resume"
        binding.tvTimerStatus.text = "Paused"
    }

    private fun stopTimer() {
        countDownTimer?.cancel()
        isTimerRunning = false
        binding.btnStartPauseTimer.text = "Start Focus"
        binding.tvTimerStatus.text = "Ready to focus"
        binding.btnCompleteLinkedTask.visibility = View.GONE
    }

    private fun updateTimerDisplay() {
        val minutes = (timeRemainingMillis / 1000) / 60
        val seconds = (timeRemainingMillis / 1000) % 60
        binding.tvTimerCountdown.text = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)

        val progress = if (totalTimeMillis > 0) ((timeRemainingMillis.toDouble() / totalTimeMillis.toDouble()) * 100).toInt() else 0
        binding.focusProgressBar.progress = progress
    }

    private fun triggerVibration() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager = getSystemService(VibratorManager::class.java)
                vibratorManager?.defaultVibrator?.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE))
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                @Suppress("DEPRECATION")
                val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
                vibrator.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
                vibrator.vibrate(500)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }
}
