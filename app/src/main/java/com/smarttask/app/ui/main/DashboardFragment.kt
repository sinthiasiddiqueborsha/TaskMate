package com.smarttask.app.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.databinding.FragmentDashboardBinding
import com.smarttask.app.ui.adapter.TaskAdapter
import com.smarttask.app.ui.task.AddTaskActivity
import com.smarttask.app.ui.task.TaskDetailsActivity
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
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

        setupHeaderDate()
        setupRecyclerView()
        setupItemTouchHelper()
        setupListeners()
        observeViewModel()
    }

    private fun setupHeaderDate() {
        val dateFormat = SimpleDateFormat("EEEE, MMM dd, yyyy", Locale.getDefault())
        binding.tvCurrentDate.text = dateFormat.format(Date())
    }

    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(
            onToggleDone = { task -> viewModel.toggleTaskDone(task) },
            onToggleArchived = { task -> viewModel.toggleTaskArchived(task) },
            onDelete = { task -> viewModel.deleteTask(task) },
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

            override fun clearView(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder) {
                super.clearView(recyclerView, viewHolder)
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

        // Daily Progress counters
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

                    val percentage = if (total > 0) (completed * 100) / total else 0
                    binding.progressBar.progress = percentage
                    binding.tvProgressPercentage.text = "$percentage%"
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
