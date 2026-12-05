package com.smarttask.app.ui.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.smarttask.app.R
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.databinding.ItemTaskBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TaskAdapter(
    private val onToggleDone: (TaskEntity) -> Unit,
    private val onToggleArchived: (TaskEntity) -> Unit,
    private val onDelete: (TaskEntity) -> Unit,
    private val onItemClick: (TaskEntity) -> Unit
) : ListAdapter<TaskEntity, TaskAdapter.TaskViewHolder>(TaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TaskViewHolder(private val binding: ItemTaskBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(task: TaskEntity) {
            val context = binding.root.context

            binding.tvTitle.text = task.title

            if (task.isDone) {
                binding.tvTitle.paintFlags = binding.tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                binding.tvTitle.paintFlags = binding.tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }

            if (!task.note.isNullOrBlank()) {
                binding.tvNote.text = task.note
                binding.tvNote.visibility = View.VISIBLE
            } else {
                binding.tvNote.visibility = View.GONE
            }

            // Priority setup
            val (priorityText, priorityColorRes) = when (task.priority) {
                TaskEntity.PRIORITY_HIGH -> Pair("High", R.color.priority_high)
                TaskEntity.PRIORITY_LOW -> Pair("Low", R.color.priority_low)
                else -> Pair("Medium", R.color.priority_medium)
            }
            binding.chipPriority.text = priorityText
            val priorityColor = ContextCompat.getColor(context, priorityColorRes)
            binding.priorityIndicator.setBackgroundColor(priorityColor)

            // Category chip setup
            if (!task.category.isNullOrBlank()) {
                binding.chipCategory.text = task.category
                binding.chipCategory.visibility = View.VISIBLE
            } else {
                binding.chipCategory.visibility = View.GONE
            }

            // Due Date setup
            if (task.dueAt != null) {
                val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                binding.tvDueDate.text = "Due: ${dateFormat.format(Date(task.dueAt))}"
                binding.tvDueDate.visibility = View.VISIBLE
            } else {
                binding.tvDueDate.visibility = View.GONE
            }

            // Checkbox state
            binding.cbIsDone.setOnCheckedChangeListener(null)
            binding.cbIsDone.isChecked = task.isDone
            binding.cbIsDone.setOnCheckedChangeListener { _, _ ->
                onToggleDone(task)
            }

            binding.root.setOnClickListener { onItemClick(task) }
        }
    }

    private class TaskDiffCallback : DiffUtil.ItemCallback<TaskEntity>() {
        override fun areItemsTheSame(oldItem: TaskEntity, newItem: TaskEntity): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: TaskEntity, newItem: TaskEntity): Boolean {
            return oldItem == newItem
        }
    }
}
