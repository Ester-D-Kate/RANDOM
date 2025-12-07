package com.attendance.system;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MainActivity extends Activity {

    private ListView studentListView;
    private Button addStudentButton;
    private Button markPresentButton;
    private Button markAbsentButton;
    private Button viewAttendanceButton;
    
    private AttendanceManager attendanceManager;
    private List<Student> students;
    private ArrayAdapter<String> adapter;
    private List<String> studentNames;
    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        studentListView = findViewById(R.id.studentListView);
        addStudentButton = findViewById(R.id.addStudentButton);
        markPresentButton = findViewById(R.id.markPresentButton);
        markAbsentButton = findViewById(R.id.markAbsentButton);
        viewAttendanceButton = findViewById(R.id.viewAttendanceButton);

        attendanceManager = new AttendanceManager(this);
        studentNames = new ArrayList<>();
        
        loadStudents();

        studentListView.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
        });

        addStudentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddStudentActivity.class);
                startActivity(intent);
            }
        });

        markPresentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedPosition >= 0) {
                    markAttendance("Present");
                } else {
                    Toast.makeText(MainActivity.this, "Select a student", Toast.LENGTH_SHORT).show();
                }
            }
        });

        markAbsentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedPosition >= 0) {
                    markAttendance("Absent");
                } else {
                    Toast.makeText(MainActivity.this, "Select a student", Toast.LENGTH_SHORT).show();
                }
            }
        });

        viewAttendanceButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ViewAttendanceActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStudents();
    }

    private void loadStudents() {
        students = attendanceManager.getAllStudents();
        studentNames.clear();
        for (Student student : students) {
            studentNames.add(student.getName() + " - " + student.getRollNo());
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, studentNames);
        studentListView.setAdapter(adapter);
    }

    private void markAttendance(String status) {
        Student student = students.get(selectedPosition);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String currentDate = sdf.format(new Date());
        
        attendanceManager.markAttendance(student.getId(), currentDate, status);
        Toast.makeText(this, "Attendance marked as " + status, Toast.LENGTH_SHORT).show();
        selectedPosition = -1;
    }
}
