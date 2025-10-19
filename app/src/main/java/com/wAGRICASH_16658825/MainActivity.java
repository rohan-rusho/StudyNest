package com.wAGRICASH_16658825;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity implements TaskAdapter.OnTaskUpdatedListener {

    private FloatingActionButton fab;
    private RecyclerView tasksRecyclerView, upcomingTasksRecyclerView;
    private TaskAdapter taskAdapter, upcomingTaskAdapter;
    private ImageButton calendarButton;
    private TextView emptyView, emptyViewUpcoming, summaryText, tasksTitle, upcomingTasksTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize TaskManager
        TaskManager.getInstance().init(getApplicationContext());

        fab = findViewById(R.id.fab);
        tasksRecyclerView = findViewById(R.id.tasks_recycler_view);
        upcomingTasksRecyclerView = findViewById(R.id.upcoming_tasks_recycler_view);
        calendarButton = findViewById(R.id.calendar_button);
        emptyView = findViewById(R.id.empty_view);
        emptyViewUpcoming = findViewById(R.id.empty_view_upcoming);
        summaryText = findViewById(R.id.summary_text);
        tasksTitle = findViewById(R.id.tasks_title);
        upcomingTasksTitle = findViewById(R.id.upcoming_tasks_title);

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, AddTaskActivity.class));
            }
        });

        calendarButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, CalendarActivity.class));
            }
        });

        tasksRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        upcomingTasksRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateTaskList();
    }

    private void updateTaskList() {
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Calendar.getInstance().getTime());
        List<Task> todaysTasks = TaskManager.getInstance().getTasksForDate(today);
        List<Task> upcomingTasks = TaskManager.getInstance().getUpcomingTasks();

        int taskCount = todaysTasks.size();
        if (taskCount == 0) {
            summaryText.setText("You have no tasks today.");
        } else {
            summaryText.setText("You have " + taskCount + " task" + (taskCount > 1 ? "s" : "") + " today.");
        }

        tasksTitle.setText("Today's Tasks");

        if (todaysTasks.isEmpty()) {
            tasksRecyclerView.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
        } else {
            tasksRecyclerView.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);
        }

        if (upcomingTasks.isEmpty()) {
            upcomingTasksRecyclerView.setVisibility(View.GONE);
            emptyViewUpcoming.setVisibility(View.VISIBLE);
        } else {
            upcomingTasksRecyclerView.setVisibility(View.VISIBLE);
            emptyViewUpcoming.setVisibility(View.GONE);
        }

        taskAdapter = new TaskAdapter(this, todaysTasks);
        taskAdapter.setOnTaskUpdatedListener(this);
        tasksRecyclerView.setAdapter(taskAdapter);

        upcomingTaskAdapter = new TaskAdapter(this, upcomingTasks);
        upcomingTaskAdapter.setOnTaskUpdatedListener(this);
        upcomingTasksRecyclerView.setAdapter(upcomingTaskAdapter);
    }

    @Override
    public void onTaskUpdated() {
        updateTaskList();
    }
}
