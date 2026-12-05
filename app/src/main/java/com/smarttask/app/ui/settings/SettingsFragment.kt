package com.smarttask.app.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.smarttask.app.R
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.databinding.FragmentSettingsBinding
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.launch

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TaskViewModel by activityViewModels {
        val app = requireActivity().application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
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
        setupDataReset()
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
