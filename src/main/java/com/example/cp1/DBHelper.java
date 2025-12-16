package com.example.cp1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    // Database name and version
    private static final String DB_NAME = "UserDB";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create users table
        db.execSQL("CREATE TABLE users(" +
                "email TEXT," +
                "username TEXT PRIMARY KEY," +
                "branch TEXT," +
                "dob TEXT," +
                "password TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop old table if exists
        db.execSQL("DROP TABLE IF EXISTS users");
        onCreate(db);
    }

    // Insert new user
    public boolean insertUser(String email, String username, String branch, String dob, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("email", email);
        cv.put("username", username);
        cv.put("branch", branch);
        cv.put("dob", dob);
        cv.put("password", password);
        long result = db.insert("users", null, cv);
        return result != -1;
    }

    // Check login
    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM users WHERE username=? AND password=?",
                new String[]{username, password});
        return c.getCount() > 0;
    }

    // Delete user by username
    public boolean deleteUser(String username) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("users", "username=?", new String[]{username}) > 0;
    }

    // Reset password using email
    public boolean resetPassword(String email, String newPass) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("password", newPass);
        return db.update("users", cv, "email=?", new String[]{email}) > 0;
    }
}
