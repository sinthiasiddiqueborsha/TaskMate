package com.smarttask.app.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.smarttask.app.R
import com.smarttask.app.databinding.ActivityMainBinding
import com.smarttask.app.ui.archive.ArchiveFragment
import com.smarttask.app.ui.history.TaskHistoryFragment
import com.smarttask.app.ui.search.SearchFilterFragment
import com.smarttask.app.ui.settings.SettingsFragment
import com.smarttask.app.ui.task.AddTaskActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        if (savedInstanceState == null) {
            loadFragment(DashboardFragment())
        }

        setupToolbarMenu()
        setupBottomNavigation()
    }

    private fun setupToolbarMenu() {
        binding.toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_add_task -> {
                    startActivity(Intent(this, AddTaskActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    loadFragment(DashboardFragment())
                    true
                }
                R.id.nav_history -> {
                    loadFragment(TaskHistoryFragment())
                    true
                }
                R.id.nav_archive -> {
                    loadFragment(ArchiveFragment())
                    true
                }
                R.id.nav_search -> {
                    loadFragment(SearchFilterFragment())
                    true
                }
                R.id.nav_settings -> {
                    loadFragment(SettingsFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
