
package com.example.campusmate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    Button btnAddTask, btnViewTasks, btnAttendance, btnProfile;

    TextView totalTasks, completedTasks, pendingTasks;
    TextView attendancePercentage, tvWelcome, tvAvatar;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseHelper = new DatabaseHelper(this);

        totalTasks = findViewById(R.id.totalTasks);
        completedTasks = findViewById(R.id.completedTasks);
        pendingTasks = findViewById(R.id.pendingTasks);
        attendancePercentage = findViewById(R.id.attendancePercentage);

        tvWelcome = findViewById(R.id.tvWelcome);
        tvAvatar = findViewById(R.id.tvAvatar);

        btnAddTask = findViewById(R.id.btnAddTask);
        btnViewTasks = findViewById(R.id.btnViewTasks);
        btnAttendance = findViewById(R.id.btnAttendance);
        btnProfile = findViewById(R.id.btnProfile);

        btnAddTask.setOnClickListener(v ->
                startActivity(new Intent(this, AddTaskActivity.class)));

        btnViewTasks.setOnClickListener(v ->
                startActivity(new Intent(this, TaskListActivity.class)));

        btnAttendance.setOnClickListener(v ->
                startActivity(new Intent(this, AttendanceActivity.class)));

        btnProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();

        loadDashboardData();
        loadStudentProfile();
    }

    private void loadDashboardData() {

        int total = databaseHelper.getTaskCount();
        int completed = databaseHelper.getCompletedTaskCount();
        int pending = databaseHelper.getPendingTaskCount();

        double attendance =
                databaseHelper.getOverallAttendancePercentage();

        totalTasks.setText(String.valueOf(total));
        completedTasks.setText(String.valueOf(completed));
        pendingTasks.setText(String.valueOf(pending));

        attendancePercentage.setText(
                String.format(Locale.getDefault(), "%.1f%%", attendance)
        );
    }

    private void loadStudentProfile() {

        SharedPreferences preferences =
                getSharedPreferences("CampusMateProfile", MODE_PRIVATE);

        String name = preferences.getString("name", "");

        if (name == null || name.trim().isEmpty()) {
            tvWelcome.setText("Welcome Back!");
            tvAvatar.setText("S");
        } else {
            name = name.trim();

            tvWelcome.setText("Welcome Back, " + name + "!");
            tvAvatar.setText(
                    name.substring(0, 1).toUpperCase(Locale.getDefault())
            );
        }
    }
}
