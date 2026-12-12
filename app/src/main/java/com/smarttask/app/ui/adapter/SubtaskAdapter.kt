package com.smarttask.app.ui.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.smarttask.app.data.local.SubtaskEntity
import com.smarttask.app.databinding.ItemSubtaskBinding

class SubtaskAdapter(
    private val onToggleCompleted: (SubtaskEntity) -> Unit,
    private val onDelete: (SubtaskEntity) -> Unit
) : ListAdapter<SubtaskEntity, SubtaskAdapter.SubtaskViewHolder>(SubtaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubtaskViewHolder {
        val binding = ItemSubtaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SubtaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SubtaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class SubtaskViewHolder(private val binding: ItemSubtaskBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(subtask: SubtaskEntity) {
            binding.tvSubtaskTitle.text = subtask.title

            if (subtask.isCompleted) {
                binding.tvSubtaskTitle.paintFlags = binding.tvSubtaskTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                binding.tvSubtaskTitle.paintFlags = binding.tvSubtaskTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }

            binding.cbSubtaskCompleted.setOnCheckedChangeListener(null)
            binding.cbSubtaskCompleted.isChecked = subtask.isCompleted
            binding.cbSubtaskCompleted.setOnCheckedChangeListener { _, _ ->
                onToggleCompleted(subtask)
            }

            binding.btnDeleteSubtask.setOnClickListener {
                onDelete(subtask)
            }
        }
    }

    private class SubtaskDiffCallback : DiffUtil.ItemCallback<SubtaskEntity>() {
        override fun areItemsTheSame(oldItem: SubtaskEntity, newItem: SubtaskEntity): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: SubtaskEntity, newItem: SubtaskEntity): Boolean {
            return oldItem == newItem
        }
    }
}
