package com.smarttask.app.ui.search

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.databinding.FragmentSearchBinding
import com.smarttask.app.ui.adapter.TaskAdapter
import com.smarttask.app.ui.task.TaskDetailsActivity
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SearchFilterFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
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
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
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
        binding.rvSearchResults.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = taskAdapter
        }
    }

    private fun setupListeners() {
        binding.etSearchQuery.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s?.toString() ?: ""
                viewModel.setSearchQuery(query)
                binding.btnClearSearch.visibility = if (query.isNotEmpty()) View.VISIBLE else View.GONE
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        binding.btnClearSearch.setOnClickListener {
            binding.etSearchQuery.text?.clear()
            viewModel.setSearchQuery("")
        }

        binding.btnResetFilters.setOnClickListener {
            resetAllFilters()
        }

        binding.chipGroupSearchFilters.setOnCheckedStateChangeListener { _, checkedIds ->
            if (checkedIds.isEmpty()) return@setOnCheckedStateChangeListener
            when (checkedIds.first()) {
                R.id.chipSearchAll -> viewModel.setPriorityFilter(null)
                R.id.chipSearchHighPriority -> viewModel.setPriorityFilter(TaskEntity.PRIORITY_HIGH)
                R.id.chipSearchMediumPriority -> viewModel.setPriorityFilter(TaskEntity.PRIORITY_MEDIUM)
                R.id.chipSearchLowPriority -> viewModel.setPriorityFilter(TaskEntity.PRIORITY_LOW)
            }
        }
    }

    private fun resetAllFilters() {
        binding.etSearchQuery.text?.clear()
        viewModel.setSearchQuery("")
        viewModel.setPriorityFilter(null)
        binding.chipSearchAll.isChecked = true
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.searchResults.collectLatest { tasks ->
                    taskAdapter.submitList(tasks)
                    if (tasks.isEmpty()) {
                        binding.layoutEmptySearchState.visibility = View.VISIBLE
                        binding.rvSearchResults.visibility = View.GONE
                    } else {
                        binding.layoutEmptySearchState.visibility = View.GONE
                        binding.rvSearchResults.visibility = View.VISIBLE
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
