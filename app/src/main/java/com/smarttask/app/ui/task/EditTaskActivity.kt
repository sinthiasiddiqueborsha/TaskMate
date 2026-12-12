package com.smarttask.app.ui.task

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.databinding.ActivityEditTaskBinding
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EditTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditTaskBinding

    private val viewModel: TaskViewModel by viewModels {
        val app = application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
    }

    private var taskId: Int = -1
    private var currentTask: TaskEntity? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        taskId = intent.getIntExtra("TASK_ID", -1)
        if (taskId == -1) {
            finish()
            return
        }

        setupToolbar()
        setupValidation()
        loadTaskData()
        setupListeners()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupValidation() {
        binding.etTitle.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (!s.isNullOrBlank()) {
                    binding.tilTitle.error = null
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun loadTaskData() {
        val app = application as SmartTaskApplication
        lifecycleScope.launch(Dispatchers.IO) {
            currentTask = app.repository.getTaskByIdDirect(taskId)
            withContext(Dispatchers.Main) {
                currentTask?.let { task ->
                    binding.etTitle.setText(task.title)
                    binding.etNote.setText(task.note)
                    binding.etCategory.setText(task.category)
                    when (task.priority) {
                        TaskEntity.PRIORITY_LOW -> binding.rbPriorityLow.isChecked = true
                        TaskEntity.PRIORITY_HIGH -> binding.rbPriorityHigh.isChecked = true
                        else -> binding.rbPriorityMedium.isChecked = true
                    }

                    if (task.isArchived) {
                        binding.btnArchive.text = getString(R.string.btn_unarchive)
                    } else {
                        binding.btnArchive.text = getString(R.string.btn_archive)
                    }
                }
            }
        }
    }

    private fun setupListeners() {
        binding.btnSaveTask.setOnClickListener {
            val task = currentTask ?: return@setOnClickListener
            val title = binding.etTitle.text?.toString() ?: ""
            val note = binding.etNote.text?.toString()
            val category = binding.etCategory.text?.toString()
            val priority = when (binding.rgPriority.checkedRadioButtonId) {
                R.id.rbPriorityLow -> TaskEntity.PRIORITY_LOW
                R.id.rbPriorityHigh -> TaskEntity.PRIORITY_HIGH
                else -> TaskEntity.PRIORITY_MEDIUM
            }

            if (title.isBlank()) {
                binding.tilTitle.error = "Task title is required"
                binding.etTitle.requestFocus()
                return@setOnClickListener
            }

            val updated = task.copy(
                title = title.trim(),
                note = note?.trim()?.ifEmpty { null },
                category = category?.trim()?.ifEmpty { null },
                priority = priority
            )

            viewModel.updateTask(updated)
            Toast.makeText(this, "Task updated successfully", Toast.LENGTH_SHORT).show()
            finish()
        }

        binding.btnArchive.setOnClickListener {
            val task = currentTask ?: return@setOnClickListener
            viewModel.toggleTaskArchived(task)
            Toast.makeText(this, if (task.isArchived) "Task unarchived" else "Task archived", Toast.LENGTH_SHORT).show()
            finish()
        }

        binding.btnDelete.setOnClickListener {
            val task = currentTask ?: return@setOnClickListener
            AlertDialog.Builder(this)
                .setTitle(R.string.btn_delete)
                .setMessage(R.string.confirm_delete_msg)
                .setPositiveButton(R.string.btn_delete) { _, _ ->
                    viewModel.deleteTask(task)
                    Toast.makeText(this, "Task deleted", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .setNegativeButton(R.string.btn_cancel, null)
                .show()
        }
    }
}
