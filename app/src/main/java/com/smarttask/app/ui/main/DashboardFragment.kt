package com.smarttask.app.ui.main

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.DecelerateInterpolator
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.databinding.FragmentDashboardBinding
import com.smarttask.app.ui.adapter.TaskAdapter
import com.smarttask.app.ui.task.AddTaskActivity
import com.smarttask.app.ui.task.TaskDetailsActivity
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import com.smarttask.app.util.StreakManager
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TaskViewModel by activityViewModels {
        val app = requireActivity().application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
    }

    private lateinit var taskAdapter: TaskAdapter
    private var filterMode = FilterMode.TODO
    private var lastProgress = 0

    enum class FilterMode {
        TODO, COMPLETED, OVERDUE, HIGH_PRIORITY
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupHeaderDateAndGreeting()
        setupRecyclerView()
        setupItemTouchHelper()
        setupListeners()
        observeViewModel()
    }

    override fun onResume() {
        super.onResume()
        updateStreakBadge()
    }

    private fun updateStreakBadge() {
        val streak = StreakManager.getCurrentStreak(requireContext())
        binding.chipStreakBadge.text = "🔥 $streak-Day Streak"
    }

    private fun setupHeaderDateAndGreeting() {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val greeting = when (hour) {
            in 5..11 -> "Good Morning, Task Master 👋"
            in 12..16 -> "Good Afternoon, Task Master 👋"
            in 17..21 -> "Good Evening, Task Master 👋"
            else -> "Hello, Task Master 🌙"
        }
        binding.tvGreeting.text = greeting

        val dateFormat = SimpleDateFormat("EEEE, MMM dd, yyyy", Locale.getDefault())
        binding.tvCurrentDate.text = dateFormat.format(Date())
    }

    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(
            onToggleDone = { task ->
                binding.root.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                viewModel.toggleTaskDone(task)
                if (!task.isDone) {
                    StreakManager.recordTaskCompletion(requireContext())
                }
                val msg = if (task.isDone) getString(R.string.msg_task_reopened) else getString(R.string.msg_task_completed)
                showSnackbarWithUndo(msg) {
                    viewModel.toggleTaskDone(task)
                }
                updateStreakBadge()
            },
            onToggleArchived = { task ->
                binding.root.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                viewModel.toggleTaskArchived(task)
            },
            onDelete = { task ->
                binding.root.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                viewModel.deleteTask(task)
                showSnackbarWithUndo(getString(R.string.msg_task_deleted)) {
                    viewModel.updateTask(task.copy(updatedAt = System.currentTimeMillis()))
                }
            },
            onItemClick = { task ->
                val intent = Intent(requireContext(), TaskDetailsActivity::class.java).apply {
                    putExtra("TASK_ID", task.id)
                }
                startActivity(intent)
            }
        )
        binding.rvTasks.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = taskAdapter
        }
    }

    private fun showSnackbarWithUndo(message: String, onUndo: () -> Unit) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG)
            .setAction(R.string.action_undo) {
                binding.root.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                onUndo()
            }
            .setAnchorView(binding.fabAddTask)
            .show()
    }

    private fun setupItemTouchHelper() {
        val callback = object : ItemTouchHelper.SimpleCallback(
            ItemTouchHelper.UP or ItemTouchHelper.DOWN,
            0
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                val fromPos = viewHolder.absoluteAdapterPosition
                val toPos = target.absoluteAdapterPosition
                taskAdapter.notifyItemMoved(fromPos, toPos)
                return true
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {}

            override fun onSelectedChanged(viewHolder: RecyclerView.ViewHolder?, actionState: Int) {
                super.onSelectedChanged(viewHolder, actionState)
                if (actionState == ItemTouchHelper.ACTION_STATE_DRAG && viewHolder != null) {
                    viewHolder.itemView.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
                    viewHolder.itemView.animate()
                        .scaleX(1.03f)
                        .scaleY(1.03f)
                        .translationZ(12f)
                        .setDuration(150)
                        .start()
                }
            }

            override fun clearView(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder) {
                super.clearView(recyclerView, viewHolder)
                viewHolder.itemView.animate()
                    .scaleX(1.0f)
                    .scaleY(1.0f)
                    .translationZ(0f)
                    .setDuration(150)
                    .start()

                val currentList = taskAdapter.currentList
                viewModel.updateTaskPositions(currentList)
            }
        }
        ItemTouchHelper(callback).attachToRecyclerView(binding.rvTasks)
    }

    private fun setupListeners() {
        binding.fabAddTask.setOnClickListener {
            val intent = Intent(requireContext(), AddTaskActivity::class.java)
            startActivity(intent)
        }

        binding.btnOpenSmartPlan.setOnClickListener {
            val bottomSheet = SmartPlanBottomSheetFragment()
            bottomSheet.show(childFragmentManager, "SmartPlanBottomSheet")
        }

        binding.chipGroupFilter.setOnCheckedStateChangeListener { _, checkedIds ->
            if (checkedIds.isEmpty()) return@setOnCheckedStateChangeListener
            when (checkedIds.first()) {
                R.id.chipFilterTodo -> filterMode = FilterMode.TODO
                R.id.chipFilterCompleted -> filterMode = FilterMode.COMPLETED
                R.id.chipFilterOverdue -> filterMode = FilterMode.OVERDUE
                R.id.chipFilterHighPriority -> filterMode = FilterMode.HIGH_PRIORITY
            }
            observeTaskListForCurrentFilter()
        }
    }

    private fun observeViewModel() {
        // Next pending priority card
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.nextPendingTask.collectLatest { task ->
                    if (task != null) {
                        binding.cardNextPending.visibility = View.VISIBLE
                        binding.tvNextPendingTitle.text = task.title
                        binding.tvNextPendingSubtitle.text = when (task.priority) {
                            TaskEntity.PRIORITY_HIGH -> "High Priority Task"
                            TaskEntity.PRIORITY_LOW -> "Low Priority Task"
                            else -> "Medium Priority Task"
                        }
                    } else {
                        binding.cardNextPending.visibility = View.GONE
                    }
                }
            }
        }

        // Daily Progress counters with ObjectAnimator
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.allActiveTasks.collectLatest { tasks ->
                    val total = tasks.size
                    val completed = tasks.count { it.isDone }
                    val pending = total - completed
                    val overdue = tasks.count { it.dueAt != null && it.dueAt < System.currentTimeMillis() && !it.isDone }

                    binding.tvTotalCount.text = total.toString()
                    binding.tvCompletedCount.text = completed.toString()
                    binding.tvPendingCount.text = pending.toString()
                    binding.tvOverdueCount.text = overdue.toString()

                    val targetPercentage = if (total > 0) (completed * 100) / total else 0

                    val animator = ObjectAnimator.ofInt(binding.progressBar, "progress", lastProgress, targetPercentage)
                    animator.duration = 500
                    animator.interpolator = DecelerateInterpolator()
                    animator.start()

                    lastProgress = targetPercentage
                    binding.tvProgressPercentage.text = "$targetPercentage%"
                }
            }
        }

        observeTaskListForCurrentFilter()
    }

    private fun observeTaskListForCurrentFilter() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                val flow = when (filterMode) {
                    FilterMode.TODO -> viewModel.todoTasks
                    FilterMode.COMPLETED -> viewModel.completedTasks
                    FilterMode.OVERDUE -> viewModel.overdueTasks
                    FilterMode.HIGH_PRIORITY -> {
                        viewModel.setPriorityFilter(TaskEntity.PRIORITY_HIGH)
                        viewModel.filteredByPriorityTasks
                    }
                }

                flow.collectLatest { tasks ->
                    taskAdapter.submitList(tasks)
                    if (tasks.isEmpty()) {
                        binding.layoutEmptyState.visibility = View.VISIBLE
                        binding.rvTasks.visibility = View.GONE
                    } else {
                        binding.layoutEmptyState.visibility = View.GONE
                        binding.rvTasks.visibility = View.VISIBLE
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
