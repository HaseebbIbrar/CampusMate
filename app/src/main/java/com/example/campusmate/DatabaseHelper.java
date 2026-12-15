
package com.example.campusmate;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "CampusMate.db";
    private static final int DATABASE_VERSION = 2;

    public static final String TABLE_TASKS = "tasks";
    public static final String TABLE_ATTENDANCE = "attendance";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String taskQuery = "CREATE TABLE " + TABLE_TASKS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT, " +
                "subject TEXT, " +
                "description TEXT, " +
                "due_date TEXT, " +
                "priority TEXT, " +
                "status TEXT DEFAULT 'Pending')";

        db.execSQL(taskQuery);

        createAttendanceTable(db);
    }

    private void createAttendanceTable(SQLiteDatabase db) {

        String query = "CREATE TABLE IF NOT EXISTS " + TABLE_ATTENDANCE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "subject TEXT UNIQUE, " +
                "total_classes INTEGER DEFAULT 0, " +
                "present_classes INTEGER DEFAULT 0, " +
                "absent_classes INTEGER DEFAULT 0)";

        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        if (oldVersion < 2) {
            createAttendanceTable(db);
        }
    }

    public boolean insertTask(String title, String subject,
                              String description, String dueDate,
                              String priority) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("title", title);
        values.put("subject", subject);
        values.put("description", description);
        values.put("due_date", dueDate);
        values.put("priority", priority);
        values.put("status", "Pending");

        return db.insert(TABLE_TASKS, null, values) != -1;
    }

    public Cursor getAllTasks() {

        SQLiteDatabase db = getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM " + TABLE_TASKS + " ORDER BY id DESC",
                null
        );
    }

    public ArrayList<Task> getTaskList() {

        ArrayList<Task> taskList = new ArrayList<>();

        Cursor cursor = getAllTasks();

        if (cursor.moveToFirst()) {
            do {
                Task task = new Task(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("title")),
                        cursor.getString(cursor.getColumnIndexOrThrow("subject")),
                        cursor.getString(cursor.getColumnIndexOrThrow("description")),
                        cursor.getString(cursor.getColumnIndexOrThrow("due_date")),
                        cursor.getString(cursor.getColumnIndexOrThrow("priority")),
                        cursor.getString(cursor.getColumnIndexOrThrow("status"))
                );

                taskList.add(task);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return taskList;
    }

    public boolean updateTaskStatus(int id, String status) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("status", status);

        return db.update(TABLE_TASKS, values, "id=?",
                new String[]{String.valueOf(id)}) > 0;
    }

    public boolean deleteTask(int id) {

        SQLiteDatabase db = getWritableDatabase();

        return db.delete(TABLE_TASKS, "id=?",
                new String[]{String.valueOf(id)}) > 0;
    }

    public int getTaskCount() {

        Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_TASKS, null);

        int count = 0;

        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }

        cursor.close();

        return count;
    }

    public int getCompletedTaskCount() {

        Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_TASKS +
                        " WHERE status='Completed'", null);

        int count = 0;

        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }

        cursor.close();

        return count;
    }

    public boolean insertSubject(String subject) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("subject", subject);

        return db.insert(TABLE_ATTENDANCE, null, values) != -1;
    }

    public ArrayList<Attendance> getAttendanceList() {

        ArrayList<Attendance> list = new ArrayList<>();

        Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT * FROM " + TABLE_ATTENDANCE + " ORDER BY subject ASC",
                null
        );

        if (cursor.moveToFirst()) {
            do {
                Attendance attendance = new Attendance(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("subject")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("total_classes")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("present_classes")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("absent_classes"))
                );

                list.add(attendance);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return list;
    }

    public boolean markAttendance(int id, boolean present) {

        SQLiteDatabase db = getWritableDatabase();

        String column = present ? "present_classes" : "absent_classes";

        db.execSQL(
                "UPDATE " + TABLE_ATTENDANCE +
                        " SET total_classes = total_classes + 1, " +
                        column + " = " + column + " + 1 " +
                        "WHERE id = ?",
                new Object[]{id}
        );

        return true;
    }

    public int getPendingTaskCount() {
        return getTaskCount() - getCompletedTaskCount();
    }

    public double getOverallAttendancePercentage() {

        Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT SUM(total_classes), SUM(present_classes) FROM " +
                        TABLE_ATTENDANCE,
                null
        );

        double percentage = 0;

        if (cursor.moveToFirst()) {
            int totalClasses = cursor.isNull(0) ? 0 : cursor.getInt(0);
            int presentClasses = cursor.isNull(1) ? 0 : cursor.getInt(1);

            if (totalClasses > 0) {
                percentage = (presentClasses * 100.0) / totalClasses;
            }
        }

        cursor.close();

        return percentage;
    }

}
