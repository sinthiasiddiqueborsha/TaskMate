package com.smarttask.app.ui.history

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.databinding.FragmentHistoryBinding
import com.smarttask.app.ui.adapter.TaskAdapter
import com.smarttask.app.ui.task.TaskDetailsActivity
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import com.smarttask.app.util.ProductivityReportHelper
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class TaskHistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TaskViewModel by activityViewModels {
        val app = requireActivity().application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
    }

    private lateinit var taskAdapter: TaskAdapter

    private val exportPdfLauncher = registerForActivityResult(ActivityResultContracts.CreateDocument("application/pdf")) { uri ->
        if (uri != null) {
            lifecycleScope.launch {
                val success = ProductivityReportHelper.generatePdfReport(requireContext(), uri)
                val msg = if (success) "PDF Report exported successfully! 📄" else "PDF Export failed"
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private val exportCsvLauncher = registerForActivityResult(ActivityResultContracts.CreateDocument("text/csv")) { uri ->
        if (uri != null) {
            lifecycleScope.launch {
                val success = ProductivityReportHelper.generateCsvReport(requireContext(), uri)
                val msg = if (success) "CSV Data exported successfully! 📊" else "CSV Export failed"
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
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
        binding.rvHistoryTasks.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = taskAdapter
        }
    }

    private fun setupListeners() {
        binding.btnExportPdf.setOnClickListener {
            exportPdfLauncher.launch("SmartTask_Productivity_Report.pdf")
        }

        binding.btnExportCsv.setOnClickListener {
            exportCsvLauncher.launch("SmartTask_Tasks_Data.csv")
        }

        binding.btnClearHistory.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle(R.string.btn_clear_history)
                .setMessage("Are you sure you want to clear your completed task history?")
                .setPositiveButton(R.string.btn_delete) { _, _ ->
                    viewModel.clearCompletedTasks()
                }
                .setNegativeButton(R.string.btn_cancel, null)
                .show()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.completedTasks.collectLatest { tasks ->
                    taskAdapter.submitList(tasks)
                    val count = tasks.size
                    binding.tvHistoryCompletedCount.text = count.toString()

                    val totalActive = viewModel.allActiveTasks.value.size
                    val rate = if (totalActive > 0) (count * 100) / totalActive else if (count > 0) 100 else 0
                    binding.tvCompletionRate.text = "$rate%"

                    if (tasks.isEmpty()) {
                        binding.layoutEmptyState.visibility = View.VISIBLE
                        binding.rvHistoryTasks.visibility = View.GONE
                    } else {
                        binding.layoutEmptyState.visibility = View.GONE
                        binding.rvHistoryTasks.visibility = View.VISIBLE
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
