
package com.example.campusmate;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Locale;

public class AttendanceActivity extends AppCompatActivity {

    RecyclerView recyclerAttendance;

    Button btnAddSubject;

    TextView tvOverallAttendance, tvAttendanceEmpty;

    DatabaseHelper databaseHelper;

    AttendanceAdapter attendanceAdapter;

    ArrayList<Attendance> attendanceList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        recyclerAttendance = findViewById(R.id.recyclerAttendance);
        btnAddSubject = findViewById(R.id.btnAddSubject);

        tvOverallAttendance = findViewById(R.id.tvOverallAttendance);
        tvAttendanceEmpty = findViewById(R.id.tvAttendanceEmpty);

        databaseHelper = new DatabaseHelper(this);

        recyclerAttendance.setLayoutManager(
                new LinearLayoutManager(this)
        );

        btnAddSubject.setOnClickListener(v -> openAddSubjectDialog());

        loadAttendance();
    }

    private void openAddSubjectDialog() {

        EditText input = new EditText(this);

        input.setHint("Enter subject name");
        input.setSingleLine(true);
        input.setPadding(40, 30, 40, 30);

        new AlertDialog.Builder(this)
                .setTitle("Add New Subject")
                .setMessage("Enter your university subject name")
                .setView(input)
                .setPositiveButton("Add", (dialog, which) -> {

                    String subject = input.getText().toString().trim();

                    if (subject.isEmpty()) {

                        Toast.makeText(
                                this,
                                "Please enter subject name",
                                Toast.LENGTH_SHORT
                        ).show();

                        return;
                    }

                    boolean inserted = databaseHelper.insertSubject(subject);

                    if (inserted) {

                        Toast.makeText(
                                this,
                                "Subject added successfully",
                                Toast.LENGTH_SHORT
                        ).show();

                        loadAttendance();

                    } else {

                        Toast.makeText(
                                this,
                                "Subject already exists",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void loadAttendance() {

        attendanceList = databaseHelper.getAttendanceList();

        attendanceAdapter = new AttendanceAdapter(
                attendanceList,
                databaseHelper,
                this::loadAttendance
        );

        recyclerAttendance.setAdapter(attendanceAdapter);

        if (attendanceList.isEmpty()) {

            tvAttendanceEmpty.setVisibility(View.VISIBLE);
            recyclerAttendance.setVisibility(View.GONE);

        } else {

            tvAttendanceEmpty.setVisibility(View.GONE);
            recyclerAttendance.setVisibility(View.VISIBLE);
        }

        calculateOverallAttendance();
    }

    private void calculateOverallAttendance() {

        int totalClasses = 0;
        int presentClasses = 0;

        for (Attendance attendance : attendanceList) {

            totalClasses += attendance.getTotalClasses();

            presentClasses += attendance.getPresentClasses();
        }

        double percentage = 0;

        if (totalClasses > 0) {
            percentage = (presentClasses * 100.0) / totalClasses;
        }

        tvOverallAttendance.setText(
                String.format(Locale.getDefault(), "%.1f%%", percentage)
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAttendance();
    }
}
