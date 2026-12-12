package com.smarttask.app.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.databinding.DialogSmartPlanDayBinding
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import com.smarttask.app.util.SmartScheduler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SmartPlanBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: DialogSmartPlanDayBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TaskViewModel by activityViewModels {
        val app = requireActivity().application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
    }

    private var proposals: List<SmartScheduler.ScheduledSlotProposal> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogSmartPlanDayBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val pendingTasks = viewModel.allActiveTasks.value
        proposals = SmartScheduler.generateSmartDayPlan(pendingTasks)

        binding.containerScheduleSlots.removeAllViews()

        if (proposals.isEmpty()) {
            val tvEmpty = TextView(requireContext()).apply {
                text = "No urgent or unscheduled tasks to reschedule! 🎉"
                setPadding(0, 16, 0, 16)
            }
            binding.containerScheduleSlots.addView(tvEmpty)
            binding.btnApplySchedule.isEnabled = false
        } else {
            proposals.forEach { proposal ->
                val itemView = TextView(requireContext()).apply {
                    text = "• ${proposal.taskTitle} ➔ ${proposal.slotLabel}"
                    textSize = 14f
                    setPadding(0, 12, 0, 12)
                }
                binding.containerScheduleSlots.addView(itemView)
            }
        }

        binding.btnApplySchedule.setOnClickListener {
            val app = requireActivity().application as SmartTaskApplication
            lifecycleScope.launch(Dispatchers.IO) {
                proposals.forEach { proposal ->
                    val task = app.repository.getTaskByIdDirect(proposal.taskId)
                    if (task != null) {
                        val updated = task.copy(dueAt = proposal.proposedTimeMillis, updatedAt = System.currentTimeMillis())
                        app.repository.updateTask(updated)
                    }
                }
                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "Smart Schedule applied successfully!", Toast.LENGTH_SHORT).show()
                    dismiss()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
