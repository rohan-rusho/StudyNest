package com.wAGRICASH_16658825;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class EditTaskActivity extends AppCompatActivity {

    private EditText taskTitle, taskDeadline, taskSubject;
    private Spinner taskPriority;
    private Button saveButton;
    private int taskPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_task);

        taskTitle = findViewById(R.id.task_title);
        taskDeadline = findViewById(R.id.task_deadline);
        taskSubject = findViewById(R.id.task_subject);
        taskPriority = findViewById(R.id.task_priority);
        saveButton = findViewById(R.id.save_button);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.priority_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        taskPriority.setAdapter(adapter);

        taskPosition = getIntent().getIntExtra("task_position", -1);

        if (taskPosition != -1) {
            Task task = TaskManager.getInstance().getTasks().get(taskPosition);
            taskTitle.setText(task.getTitle());
            taskDeadline.setText(task.getDeadline());
            taskSubject.setText(task.getSubject());
            // Set spinner selection
            String[] priorities = getResources().getStringArray(R.array.priority_array);
            for (int i = 0; i < priorities.length; i++) {
                if (priorities[i].equals(task.getPriority())) {
                    taskPriority.setSelection(i);
                    break;
                }
            }
        }

        taskDeadline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = taskTitle.getText().toString();
                String deadline = taskDeadline.getText().toString();
                String subject = taskSubject.getText().toString();
                String priority = taskPriority.getSelectedItem().toString();

                Task updatedTask = new Task(title, deadline, subject, priority);
                TaskManager.getInstance().getTasks().set(taskPosition, updatedTask);

                finish();
            }
        });
    }

    private void showDatePickerDialog() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        taskDeadline.setText(year + "-" + (monthOfYear + 1) + "-" + dayOfMonth);
                    }
                }, year, month, day);
        datePickerDialog.show();
    }
}
