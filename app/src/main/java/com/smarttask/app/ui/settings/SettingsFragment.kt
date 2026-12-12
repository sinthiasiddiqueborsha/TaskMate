package com.smarttask.app.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.chip.Chip
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.databinding.FragmentSettingsBinding
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import com.smarttask.app.util.BackupRestoreHelper
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TaskViewModel by activityViewModels {
        val app = requireActivity().application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
    }

    private val exportJsonLauncher = registerForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) {
            viewLifecycleOwner.lifecycleScope.launch {
                val success = BackupRestoreHelper.exportDataToJson(requireContext(), uri)
                val msg = if (success) "Backup exported successfully!" else "Export failed"
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private val importJsonLauncher = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            viewLifecycleOwner.lifecycleScope.launch {
                val success = BackupRestoreHelper.importDataFromJson(requireContext(), uri)
                val msg = if (success) "Backup imported successfully!" else "Import failed"
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupThemeListeners()
        setupCategoryManager()
        setupBackupRestore()
        setupDataReset()
        observeCategories()
    }

    private fun setupThemeListeners() {
        binding.rgTheme.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rbThemeLight -> {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                }
                R.id.rbThemeDark -> {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                }
                R.id.rbThemeSystem -> {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
                }
            }
        }
    }

    private fun setupCategoryManager() {
        binding.btnAddCategory.setOnClickListener {
            showAddCategoryDialog()
        }
    }

    private fun setupBackupRestore() {
        binding.btnExportJson.setOnClickListener {
            exportJsonLauncher.launch("SmartTask_Backup.json")
        }

        binding.btnImportJson.setOnClickListener {
            importJsonLauncher.launch(arrayOf("application/json", "*/*"))
        }
    }

    private fun showAddCategoryDialog() {
        val input = EditText(requireContext()).apply {
            hint = "Category name"
        }
        AlertDialog.Builder(requireContext())
            .setTitle("Add Custom Category")
            .setView(input)
            .setPositiveButton("Add") { _, _ ->
                val name = input.text.toString()
                if (name.isNotBlank()) {
                    viewModel.insertCategory(name)
                    Toast.makeText(requireContext(), "Category added", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun observeCategories() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.customCategories.collectLatest { categories ->
                    binding.chipGroupCustomCategories.removeAllViews()
                    categories.forEach { category ->
                        val chip = Chip(requireContext()).apply {
                            text = category.name
                            isCloseIconVisible = !category.isDefault
                            setOnCloseIconClickListener {
                                viewModel.deleteCategory(category)
                                Toast.makeText(requireContext(), "Category deleted", Toast.LENGTH_SHORT).show()
                            }
                        }
                        binding.chipGroupCustomCategories.addView(chip)
                    }
                }
            }
        }
    }

    private fun setupDataReset() {
        binding.btnResetAllData.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle(R.string.btn_reset_all_data)
                .setMessage(R.string.confirm_reset_data_msg)
                .setPositiveButton("Reset") { _, _ ->
                    viewLifecycleOwner.lifecycleScope.launch {
                        (requireActivity().application as SmartTaskApplication).repository.deleteAllTasks()
                        Toast.makeText(requireContext(), "All app data reset", Toast.LENGTH_SHORT).show()
                    }
                }
                .setNegativeButton(R.string.btn_cancel, null)
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
