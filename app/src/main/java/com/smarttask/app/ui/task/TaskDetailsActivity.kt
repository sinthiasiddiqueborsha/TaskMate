package com.smarttask.app.ui.task

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.databinding.ActivityTaskDetailsBinding
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.runBlocking
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TaskDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTaskDetailsBinding

    private val viewModel: TaskViewModel by viewModels {
        val app = application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
    }

    private var taskId: Int = -1
    private var currentTask: TaskEntity? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTaskDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        taskId = intent.getIntExtra("TASK_ID", -1)
        if (taskId == -1) {
            finish()
            return
        }

        setupToolbar()
        setupListeners()
    }

    override fun onResume() {
        super.onResume()
        loadTaskDetails()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun loadTaskDetails() {
        val app = application as SmartTaskApplication
        runBlocking {
            currentTask = app.repository.getTaskByIdDirect(taskId)
        }
        currentTask?.let { task ->
            binding.tvTitle.text = task.title

            if (!task.note.isNullOrBlank()) {
                binding.tvNote.text = task.note
            } else {
                binding.tvNote.text = "No additional notes or description provided."
            }

            if (!task.category.isNullOrBlank()) {
                binding.chipCategory.text = task.category
                binding.chipCategory.visibility = View.VISIBLE
            } else {
                binding.chipCategory.visibility = View.GONE
            }

            val priorityLabel = when (task.priority) {
                TaskEntity.PRIORITY_HIGH -> "High Priority"
                TaskEntity.PRIORITY_LOW -> "Low Priority"
                else -> "Medium Priority"
            }
            binding.chipPriority.text = priorityLabel

            if (task.isDone) {
                binding.tvStatusBadge.text = getString(R.string.status_done)
                binding.btnToggleDone.text = getString(R.string.btn_reopen)
            } else {
                binding.tvStatusBadge.text = getString(R.string.status_pending)
                binding.btnToggleDone.text = getString(R.string.btn_mark_done)
            }

            val dateFormat = SimpleDateFormat("MMM dd, yyyy 'at' hh:mm a", Locale.getDefault())
            binding.tvCreatedAt.text = "Created: ${dateFormat.format(Date(task.createdAt))}"

            if (task.dueAt != null) {
                binding.tvDueDate.text = "Due Date: ${dateFormat.format(Date(task.dueAt))}"
                binding.tvDueDate.visibility = View.VISIBLE
            } else {
                binding.tvDueDate.visibility = View.GONE
            }

            if (task.completedAt != null) {
                binding.tvCompletedAt.text = "Completed: ${dateFormat.format(Date(task.completedAt))}"
                binding.tvCompletedAt.visibility = View.VISIBLE
            } else {
                binding.tvCompletedAt.visibility = View.GONE
            }
        }
    }

    private fun setupListeners() {
        binding.btnToggleDone.setOnClickListener {
            currentTask?.let { task ->
                viewModel.toggleTaskDone(task)
                loadTaskDetails()
            }
        }

        binding.btnEdit.setOnClickListener {
            val intent = Intent(this, EditTaskActivity::class.java).apply {
                putExtra("TASK_ID", taskId)
            }
            startActivity(intent)
        }
    }
}
