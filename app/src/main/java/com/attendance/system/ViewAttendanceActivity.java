package com.attendance.system;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.List;

public class ViewAttendanceActivity extends Activity {

    private EditText dateEditText;
    private Button searchButton;
    private ListView attendanceListView;
    
    private AttendanceManager attendanceManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_attendance);

        dateEditText = findViewById(R.id.dateEditText);
        searchButton = findViewById(R.id.searchButton);
        attendanceListView = findViewById(R.id.attendanceListView);

        attendanceManager = new AttendanceManager(this);

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String date = dateEditText.getText().toString();

                if (date.isEmpty()) {
                    Toast.makeText(ViewAttendanceActivity.this, "Enter date", Toast.LENGTH_SHORT).show();
                } else {
                    List<String> attendanceList = attendanceManager.getAttendanceByDate(date);
                    
                    if (attendanceList.isEmpty()) {
                        Toast.makeText(ViewAttendanceActivity.this, "No records found", Toast.LENGTH_SHORT).show();
                    } else {
                        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            ViewAttendanceActivity.this, 
                            android.R.layout.simple_list_item_1, 
                            attendanceList
                        );
                        attendanceListView.setAdapter(adapter);
                    }
                }
            }
        });
    }
}
