package com.attendance.system;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddStudentActivity extends Activity {

    private EditText nameEditText;
    private EditText rollNoEditText;
    private Button saveButton;
    
    private AttendanceManager attendanceManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        nameEditText = findViewById(R.id.nameEditText);
        rollNoEditText = findViewById(R.id.rollNoEditText);
        saveButton = findViewById(R.id.saveButton);

        attendanceManager = new AttendanceManager(this);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameEditText.getText().toString();
                String rollNo = rollNoEditText.getText().toString();

                if (name.isEmpty() || rollNo.isEmpty()) {
                    Toast.makeText(AddStudentActivity.this, "Fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    attendanceManager.addStudent(name, rollNo);
                    Toast.makeText(AddStudentActivity.this, "Student added", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        });
    }
}
