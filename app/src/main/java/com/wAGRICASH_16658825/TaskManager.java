package com.wAGRICASH_16658825;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TaskManager {

    private static TaskManager instance;
    private List<Task> tasks;
    private SharedPreferences sharedPreferences;
    private Gson gson;

    private static final String PREFS_NAME = "task_prefs";
    private static final String TASKS_KEY = "tasks";

    private TaskManager() {
        tasks = new ArrayList<>();
        gson = new Gson();
    }

    public static synchronized TaskManager getInstance() {
        if (instance == null) {
            instance = new TaskManager();
        }
        return instance;
    }

    public void init(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        loadTasks();
    }

    private void saveTasks() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        String json = gson.toJson(tasks);
        editor.putString(TASKS_KEY, json);
        editor.apply();
    }

    private void loadTasks() {
        String json = sharedPreferences.getString(TASKS_KEY, null);
        if (json != null) {
            Type type = new TypeToken<ArrayList<Task>>() {}.getType();
            tasks = gson.fromJson(json, type);
        }
    }

    public void addTask(Task task) {
        tasks.add(task);
        saveTasks();
    }

    public void removeTask(Task task) {
        tasks.remove(task);
        saveTasks();
    }

    public void updateTask(int position, Task task) {
        if (position >= 0 && position < tasks.size()) {
            tasks.set(position, task);
            saveTasks();
        }
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public List<Task> getTasksForDate(String date) {
        List<Task> tasksForDate = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getDeadline().equals(date)) {
                tasksForDate.add(task);
            }
        }
        return tasksForDate;
    }

    public List<Task> getUpcomingTasks() {
        List<Task> upcomingTasks = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0); // Omit time-of-day from comparison
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        Date today = cal.getTime();

        for (Task task : tasks) {
            try {
                Date taskDate = sdf.parse(task.getDeadline());
                if (taskDate != null && taskDate.after(today)) {
                    upcomingTasks.add(task);
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return upcomingTasks;
    }
}
