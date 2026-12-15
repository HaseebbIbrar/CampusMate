
package com.example.campusmate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    EditText etStudentName, etRegistration, etEmail;
    EditText etUniversity, etDepartment, etSemester;

    Button btnSaveProfile, btnClearProfile;

    SharedPreferences preferences;

    private static final String PREF_NAME = "CampusMateProfile";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etStudentName = findViewById(R.id.etStudentName);
        etRegistration = findViewById(R.id.etRegistration);
        etEmail = findViewById(R.id.etEmail);

        etUniversity = findViewById(R.id.etUniversity);
        etDepartment = findViewById(R.id.etDepartment);
        etSemester = findViewById(R.id.etSemester);

        btnSaveProfile = findViewById(R.id.btnSaveProfile);
        btnClearProfile = findViewById(R.id.btnClearProfile);

        preferences = getSharedPreferences(
                PREF_NAME,
                MODE_PRIVATE
        );

        loadProfile();

        btnSaveProfile.setOnClickListener(v -> saveProfile());

        btnClearProfile.setOnClickListener(v -> clearProfile());
    }

    private void saveProfile() {

        String name = etStudentName.getText().toString().trim();
        String registration = etRegistration.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        String university = etUniversity.getText().toString().trim();
        String department = etDepartment.getText().toString().trim();
        String semester = etSemester.getText().toString().trim();

        if (name.isEmpty()) {
            etStudentName.setError("Enter your name");
            etStudentName.requestFocus();
            return;
        }

        if (registration.isEmpty()) {
            etRegistration.setError("Enter registration number");
            etRegistration.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            etEmail.setError("Enter email address");
            etEmail.requestFocus();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email address");
            etEmail.requestFocus();
            return;
        }

        if (university.isEmpty()) {
            etUniversity.setError("Enter university name");
            etUniversity.requestFocus();
            return;
        }

        if (department.isEmpty()) {
            etDepartment.setError("Enter department");
            etDepartment.requestFocus();
            return;
        }

        if (semester.isEmpty()) {
            etSemester.setError("Enter semester");
            etSemester.requestFocus();
            return;
        }

        SharedPreferences.Editor editor = preferences.edit();

        editor.putString("name", name);
        editor.putString("registration", registration);
        editor.putString("email", email);
        editor.putString("university", university);
        editor.putString("department", department);
        editor.putString("semester", semester);

        editor.apply();

        Toast.makeText(
                this,
                "Profile saved successfully!",
                Toast.LENGTH_SHORT
        ).show();
    }

    private void loadProfile() {

        etStudentName.setText(
                preferences.getString("name", "")
        );

        etRegistration.setText(
                preferences.getString("registration", "")
        );

        etEmail.setText(
                preferences.getString("email", "")
        );

        etUniversity.setText(
                preferences.getString("university", "")
        );

        etDepartment.setText(
                preferences.getString("department", "")
        );

        etSemester.setText(
                preferences.getString("semester", "")
        );
    }

    private void clearProfile() {

        preferences.edit().clear().apply();

        etStudentName.setText("");
        etRegistration.setText("");
        etEmail.setText("");

        etUniversity.setText("");
        etDepartment.setText("");
        etSemester.setText("");

        Toast.makeText(
                this,
                "Profile cleared successfully!",
                Toast.LENGTH_SHORT
        ).show();
    }
}
