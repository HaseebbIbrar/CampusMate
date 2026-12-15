
package com.example.campusmate;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.Locale;

public class AddTaskActivity extends AppCompatActivity {

    EditText etTitle, etSubject, etDescription;
    Button btnDate, btnSaveTask;
    Spinner spPriority;

    DatabaseHelper databaseHelper;

    String selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        etTitle = findViewById(R.id.etTitle);
        etSubject = findViewById(R.id.etSubject);
        etDescription = findViewById(R.id.etDescription);

        btnDate = findViewById(R.id.btnDate);
        btnSaveTask = findViewById(R.id.btnSaveTask);

        spPriority = findViewById(R.id.spPriority);

        databaseHelper = new DatabaseHelper(this);

        String[] priorities = {"Low", "Medium", "High"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                priorities
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spPriority.setAdapter(adapter);

        btnDate.setOnClickListener(v -> openDatePicker());

        btnSaveTask.setOnClickListener(v -> saveAssignment());
    }

    private void openDatePicker() {

        Calendar calendar = Calendar.getInstance();

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {

                    selectedDate = String.format(
                            Locale.getDefault(),
                            "%02d/%02d/%04d",
                            selectedDay,
                            selectedMonth + 1,
                            selectedYear
                    );

                    btnDate.setText(selectedDate);
                },
                year,
                month,
                day
        );

        datePickerDialog.getDatePicker().setMinDate(
                System.currentTimeMillis() - 1000
        );

        datePickerDialog.show();
    }

    private void saveAssignment() {

        String title = etTitle.getText().toString().trim();
        String subject = etSubject.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        String priority = spPriority.getSelectedItem().toString();

        if (title.isEmpty()) {
            etTitle.setError("Please enter assignment title");
            etTitle.requestFocus();
            return;
        }

        if (subject.isEmpty()) {
            etSubject.setError("Please enter subject name");
            etSubject.requestFocus();
            return;
        }

        if (selectedDate.isEmpty()) {
            Toast.makeText(
                    this,
                    "Please select assignment due date",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        boolean inserted = databaseHelper.insertTask(
                title,
                subject,
                description,
                selectedDate,
                priority
        );

        if (inserted) {

            Toast.makeText(
                    this,
                    "Assignment saved successfully!",
                    Toast.LENGTH_SHORT
            ).show();

            finish();

        } else {

            Toast.makeText(
                    this,
                    "Failed to save assignment",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}
