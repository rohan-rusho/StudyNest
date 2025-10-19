package com.wAGRICASH_16658825;

import android.os.Bundle;
import android.view.View;
import android.widget.CalendarView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class CalendarActivity extends AppCompatActivity {

    private CalendarView calendarView;
    private RecyclerView tasksRecyclerView;
    private TextView emptyView;
    private TaskAdapter taskAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);

        calendarView = findViewById(R.id.calendarView);
        tasksRecyclerView = findViewById(R.id.tasks_recycler_view_calendar);
        emptyView = findViewById(R.id.empty_view_calendar);

        tasksRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Set initial date
        updateTasksForDate(Calendar.getInstance());

        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
                Calendar selectedDate = Calendar.getInstance();
                selectedDate.set(year, month, dayOfMonth);
                updateTasksForDate(selectedDate);
            }
        });
    }

    private void updateTasksForDate(Calendar date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String selectedDate = sdf.format(date.getTime());

        List<Task> tasks = TaskManager.getInstance().getTasksForDate(selectedDate);

        if (tasks.isEmpty()) {
            tasksRecyclerView.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
        } else {
            tasksRecyclerView.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);
        }

        taskAdapter = new TaskAdapter(this, tasks);
        tasksRecyclerView.setAdapter(taskAdapter);
    }
}
