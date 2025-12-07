package com.attendance.system;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class AttendanceManager {

    private DatabaseHelper dbHelper;

    public AttendanceManager(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public long addStudent(String name, String rollNo) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_NAME, name);
        values.put(DatabaseHelper.COLUMN_ROLL_NO, rollNo);
        long id = db.insert(DatabaseHelper.TABLE_STUDENTS, null, values);
        db.close();
        return id;
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_STUDENTS, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                Student student = new Student();
                student.setId(cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_ID)));
                student.setName(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_NAME)));
                student.setRollNo(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_ROLL_NO)));
                students.add(student);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return students;
    }

    public long markAttendance(int studentId, String date, String status) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_STUDENT_ID, studentId);
        values.put(DatabaseHelper.COLUMN_DATE, date);
        values.put(DatabaseHelper.COLUMN_STATUS, status);
        long id = db.insert(DatabaseHelper.TABLE_ATTENDANCE, null, values);
        db.close();
        return id;
    }

    public List<String> getAttendanceByDate(String date) {
        List<String> attendanceList = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String query = "SELECT s.name, s.roll_no, a.status FROM " + 
                       DatabaseHelper.TABLE_STUDENTS + " s INNER JOIN " + 
                       DatabaseHelper.TABLE_ATTENDANCE + " a ON s.id = a.student_id WHERE a.date = ?";
        
        Cursor cursor = db.rawQuery(query, new String[]{date});

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(0);
                String rollNo = cursor.getString(1);
                String status = cursor.getString(2);
                attendanceList.add(name + " - " + rollNo + " - " + status);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return attendanceList;
    }
}
