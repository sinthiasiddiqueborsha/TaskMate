package com.smarttask.app.ui.task

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.databinding.ActivityTaskDetailsBinding
import com.smarttask.app.ui.adapter.SubtaskAdapter
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TaskDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTaskDetailsBinding

    private val viewModel: TaskViewModel by viewModels {
        val app = application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
    }

    private lateinit var subtaskAdapter: SubtaskAdapter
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
        setupSubtaskRecyclerView()
        setupListeners()
        observeSubtasks()
    }

    override fun onResume() {
        super.onResume()
        loadTaskDetails()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupSubtaskRecyclerView() {
        subtaskAdapter = SubtaskAdapter(
            onToggleCompleted = { subtask -> viewModel.toggleSubtaskCompleted(subtask) },
            onDelete = { subtask -> viewModel.deleteSubtask(subtask) }
        )
        binding.rvSubtasks.apply {
            layoutManager = LinearLayoutManager(this@TaskDetailsActivity)
            adapter = subtaskAdapter
        }
    }

    private fun observeSubtasks() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.getSubtasksForTask(taskId).collectLatest { subtasks ->
                    subtaskAdapter.submitList(subtasks)
                    val total = subtasks.size
                    val completed = subtasks.count { it.isCompleted }
                    binding.tvSubtaskProgressText.text = "$completed/$total Completed"
                    val progress = if (total > 0) (completed * 100) / total else 0
                    binding.subtaskProgressBar.progress = progress
                }
            }
        }
    }

    private fun loadTaskDetails() {
        val app = application as SmartTaskApplication
        lifecycleScope.launch(Dispatchers.IO) {
            currentTask = app.repository.getTaskByIdDirect(taskId)
            withContext(Dispatchers.Main) {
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
                        binding.chipStatus.text = getString(R.string.status_done)
                        binding.btnToggleDone.text = getString(R.string.btn_reopen)
                    } else {
                        binding.chipStatus.text = getString(R.string.status_pending)
                        binding.btnToggleDone.text = getString(R.string.btn_mark_done)
                    }

                    if (!task.locationName.isNullOrBlank()) {
                        binding.tvLocationName.text = task.locationName
                        binding.cardLocation.visibility = View.VISIBLE
                        binding.btnOpenDirections.setOnClickListener {
                            val uri = if (task.latitude != null && task.longitude != null) {
                                Uri.parse("geo:${task.latitude},${task.longitude}?q=${task.latitude},${task.longitude}(${Uri.encode(task.locationName)})")
                            } else {
                                Uri.parse("geo:0,0?q=${Uri.encode(task.locationName)}")
                            }
                            val intent = Intent(Intent.ACTION_VIEW, uri)
                            try {
                                startActivity(intent)
                            } catch (e: Exception) {
                                Toast.makeText(this@TaskDetailsActivity, "No maps app found", Toast.LENGTH_SHORT).show()
                            }
                        }
                    } else {
                        binding.cardLocation.visibility = View.GONE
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
        }
    }

    private fun setupListeners() {
        binding.btnAddSubtask.setOnClickListener {
            val title = binding.etNewSubtaskTitle.text?.toString() ?: ""
            if (title.isNotBlank()) {
                viewModel.insertSubtask(parentTaskId = taskId, title = title)
                binding.etNewSubtaskTitle.text?.clear()
            }
        }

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
