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

            // Priority setup with M3 tonal container colors
            val (priorityText, priorityBgColorRes, priorityTextColorRes, barColorRes) = when (task.priority) {
                TaskEntity.PRIORITY_HIGH -> PriorityTonalInfo("High", R.color.priority_high_container, R.color.on_priority_high_container, R.color.priority_high)
                TaskEntity.PRIORITY_LOW -> PriorityTonalInfo("Low", R.color.priority_low_container, R.color.on_priority_low_container, R.color.priority_low)
                else -> PriorityTonalInfo("Medium", R.color.priority_medium_container, R.color.on_priority_medium_container, R.color.priority_medium)
            }
            binding.chipPriority.text = priorityText
            binding.chipPriority.setChipBackgroundColorResource(priorityBgColorRes)
            binding.chipPriority.setTextColor(ContextCompat.getColor(context, priorityTextColorRes))
            binding.priorityIndicator.setBackgroundColor(ContextCompat.getColor(context, barColorRes))

            // Category chip setup with M3 tonal container colors
            if (!task.category.isNullOrBlank()) {
                binding.chipCategory.text = task.category
                binding.chipCategory.setChipBackgroundColorResource(R.color.category_container)
                binding.chipCategory.setTextColor(ContextCompat.getColor(context, R.color.on_category_container))
                binding.chipCategory.visibility = View.VISIBLE
            } else {
                binding.chipCategory.visibility = View.GONE
            }

            // Due Date & Overdue setup
            if (task.dueAt != null) {
                val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                val isOverdue = task.dueAt < System.currentTimeMillis() && !task.isDone
                if (isOverdue) {
                    binding.tvDueDate.text = "Overdue: ${dateFormat.format(Date(task.dueAt))}"
                    binding.tvDueDate.setTextColor(ContextCompat.getColor(context, R.color.on_overdue_container))
                    binding.cardTask.setCardBackgroundColor(ContextCompat.getColor(context, R.color.overdue_container))
                } else {
                    binding.tvDueDate.text = "Due: ${dateFormat.format(Date(task.dueAt))}"
                    binding.tvDueDate.setTextColor(ContextCompat.getColor(context, R.color.secondary_text))
                    binding.cardTask.setCardBackgroundColor(ContextCompat.getColor(context, R.color.surface))
                }
                binding.tvDueDate.visibility = View.VISIBLE
            } else {
                binding.tvDueDate.visibility = View.GONE
                binding.cardTask.setCardBackgroundColor(ContextCompat.getColor(context, R.color.surface))
            }

            // Checkbox state
            binding.cbIsDone.setOnCheckedChangeListener(null)
            binding.cbIsDone.isChecked = task.isDone
            binding.cbIsDone.setOnCheckedChangeListener { _, _ ->
                onToggleDone(task)
            }

            binding.btnArchiveTask.setOnClickListener {
                onToggleArchived(task)
            }

            binding.root.setOnClickListener { onItemClick(task) }
        }
    }

    private data class PriorityTonalInfo(
        val text: String,
        val bgRes: Int,
        val textRes: Int,
        val barRes: Int
    )

    private class TaskDiffCallback : DiffUtil.ItemCallback<TaskEntity>() {
        override fun areItemsTheSame(oldItem: TaskEntity, newItem: TaskEntity): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: TaskEntity, newItem: TaskEntity): Boolean {
            return oldItem == newItem
        }
    }
}
