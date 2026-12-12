package com.smarttask.app.ui.archive

import android.content.Intent
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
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
import com.smarttask.app.databinding.FragmentArchiveBinding
import com.smarttask.app.ui.adapter.TaskAdapter
import com.smarttask.app.ui.task.TaskDetailsActivity
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ArchiveFragment : Fragment() {

    private var _binding: FragmentArchiveBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TaskViewModel by activityViewModels {
        val app = requireActivity().application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
    }

    private lateinit var taskAdapter: TaskAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArchiveBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSwipeGestures()
        setupListeners()
        observeViewModel()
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
        binding.rvArchiveTasks.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = taskAdapter
        }
    }

    private fun setupSwipeGestures() {
        val callback = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                viewHolder.itemView.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                val position = viewHolder.absoluteAdapterPosition
                if (position in 0 until taskAdapter.currentList.size) {
                    val task = taskAdapter.currentList[position]
                    if (direction == ItemTouchHelper.RIGHT) {
                        // Restore task
                        viewModel.toggleTaskArchived(task)
                        showSnackbarWithUndo(getString(R.string.msg_task_restored)) {
                            viewModel.toggleTaskArchived(task)
                        }
                    } else {
                        // Delete task
                        viewModel.deleteTask(task)
                        showSnackbarWithUndo(getString(R.string.msg_task_deleted)) {
                            viewModel.updateTask(task.copy(updatedAt = System.currentTimeMillis()))
                        }
                    }
                }
            }
        }
        ItemTouchHelper(callback).attachToRecyclerView(binding.rvArchiveTasks)
    }

    private fun showSnackbarWithUndo(message: String, onUndo: () -> Unit) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG)
            .setAction(R.string.action_undo) {
                binding.root.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                onUndo()
            }
            .show()
    }

    private fun setupListeners() {
        binding.btnClearArchive.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle(R.string.btn_clear_archive)
                .setMessage(R.string.confirm_clear_archive_msg)
                .setPositiveButton(R.string.btn_delete) { _, _ ->
                    viewModel.clearArchivedTasks()
                }
                .setNegativeButton(R.string.btn_cancel, null)
                .show()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.archivedTasks.collectLatest { tasks ->
                    taskAdapter.submitList(tasks)
                    if (tasks.isEmpty()) {
                        binding.layoutEmptyState.visibility = View.VISIBLE
                        binding.rvArchiveTasks.visibility = View.GONE
                    } else {
                        binding.layoutEmptyState.visibility = View.GONE
                        binding.rvArchiveTasks.visibility = View.VISIBLE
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
