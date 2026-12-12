package com.smarttask.app.ui.calendar

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.databinding.ActivityCalendarBinding
import com.smarttask.app.ui.adapter.TaskAdapter
import com.smarttask.app.ui.task.AddTaskActivity
import com.smarttask.app.ui.task.TaskDetailsActivity
import com.smarttask.app.ui.viewmodel.TaskViewModel
import com.smarttask.app.ui.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class CalendarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalendarBinding

    private val viewModel: TaskViewModel by viewModels {
        val app = application as SmartTaskApplication
        TaskViewModelFactory(app.repository)
    }

    private lateinit var calendarTaskAdapter: TaskAdapter
    private lateinit var unscheduledTaskAdapter: TaskAdapter

    private val selectedCalendar: Calendar = Calendar.getInstance()

    companion object {
        const val EXTRA_SELECTED_DATE_MILLIS = "EXTRA_SELECTED_DATE_MILLIS"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalendarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerViews()
        setupCalendarView()
        setupListeners()
        observeTasks()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupRecyclerViews() {
        calendarTaskAdapter = TaskAdapter(
            onToggleDone = { task -> viewModel.toggleTaskDone(task) },
            onToggleArchived = { task -> viewModel.toggleTaskArchived(task) },
            onDelete = { task -> viewModel.deleteTask(task) },
            onItemClick = { task -> openTaskDetails(task) }
        )
        binding.rvCalendarTasks.apply {
            layoutManager = LinearLayoutManager(this@CalendarActivity)
            adapter = calendarTaskAdapter
        }

        unscheduledTaskAdapter = TaskAdapter(
            onToggleDone = { task -> viewModel.toggleTaskDone(task) },
            onToggleArchived = { task -> viewModel.toggleTaskArchived(task) },
            onDelete = { task -> viewModel.deleteTask(task) },
            onItemClick = { task -> openTaskDetails(task) }
        )
        binding.rvUnscheduledTasks.apply {
            layoutManager = LinearLayoutManager(this@CalendarActivity)
            adapter = unscheduledTaskAdapter
        }
    }

    private fun openTaskDetails(task: TaskEntity) {
        val intent = Intent(this, TaskDetailsActivity::class.java).apply {
            putExtra("TASK_ID", task.id)
        }
        startActivity(intent)
    }

    private fun setupCalendarView() {
        updateDateHeader()
        binding.calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            selectedCalendar.set(Calendar.YEAR, year)
            selectedCalendar.set(Calendar.MONTH, month)
            selectedCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)
            updateDateHeader()
            filterAndSubmitTasks(viewModel.allActiveTasks.value)
        }
    }

    private fun updateDateHeader() {
        val dateFormat = SimpleDateFormat("EEEE, MMM dd, yyyy", Locale.getDefault())
        binding.tvSelectedDateHeader.text = "Tasks for ${dateFormat.format(selectedCalendar.time)}"
    }

    private fun setupListeners() {
        binding.fabAddTaskForDate.setOnClickListener {
            val intent = Intent(this, AddTaskActivity::class.java).apply {
                putExtra(EXTRA_SELECTED_DATE_MILLIS, selectedCalendar.timeInMillis)
            }
            startActivity(intent)
        }
    }

    private fun observeTasks() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.allActiveTasks.collectLatest { tasks ->
                    filterAndSubmitTasks(tasks)
                }
            }
        }
    }

    private fun filterAndSubmitTasks(allTasks: List<TaskEntity>) {
        val startOfDay = getStartOfDay(selectedCalendar)
        val endOfDay = getEndOfDay(selectedCalendar)

        val tasksForDate = allTasks.filter { task ->
            task.dueAt != null && task.dueAt in startOfDay..endOfDay
        }

        val unscheduledTasks = allTasks.filter { task ->
            task.dueAt == null && !task.isDone
        }

        calendarTaskAdapter.submitList(tasksForDate)
        unscheduledTaskAdapter.submitList(unscheduledTasks)

        if (tasksForDate.isEmpty()) {
            binding.tvCalendarEmpty.visibility = View.VISIBLE
            binding.rvCalendarTasks.visibility = View.GONE
        } else {
            binding.tvCalendarEmpty.visibility = View.GONE
            binding.rvCalendarTasks.visibility = View.VISIBLE
        }
    }

    private fun getStartOfDay(cal: Calendar): Long {
        val clone = cal.clone() as Calendar
        clone.set(Calendar.HOUR_OF_DAY, 0)
        clone.set(Calendar.MINUTE, 0)
        clone.set(Calendar.SECOND, 0)
        clone.set(Calendar.MILLISECOND, 0)
        return clone.timeInMillis
    }

    private fun getEndOfDay(cal: Calendar): Long {
        val clone = cal.clone() as Calendar
        clone.set(Calendar.HOUR_OF_DAY, 23)
        clone.set(Calendar.MINUTE, 59)
        clone.set(Calendar.SECOND, 59)
        clone.set(Calendar.MILLISECOND, 999)
        return clone.timeInMillis
    }
}
