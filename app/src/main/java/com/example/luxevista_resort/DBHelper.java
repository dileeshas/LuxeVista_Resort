package com.example.luxevista_resort;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "luxevista.db"; // Database name
    public static final String TABLE_NAME = "bookings"; // Table name

    // Booking Table Columns
    public static final String COL_1 = "ID"; // Primary Key
    public static final String COL_2 = "RoomType";
    public static final String COL_3 = "CheckIn";
    public static final String COL_4 = "CheckOut";
    public static final String COL_5 = "Services";
    public static final String COL_6 = "TotalPrice";

    // User Registration Table
    public static final String TABLE_NAME_USER_REGISTRATION = "user_registration";
    public static final String COL_14 = "reg_id";
    public static final String COL_15 = "name";
    public static final String COL_16 = "username";
    public static final String COL_17 = "password";

    public DBHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase DB) {
        DB.execSQL("CREATE TABLE " + TABLE_NAME + " (" +
                COL_1 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_2 + " TEXT, " +
                COL_3 + " TEXT, " +
                COL_4 + " TEXT, " +
                COL_5 + " TEXT, " +
                COL_6 + " REAL)");

        DB.execSQL("CREATE TABLE " + TABLE_NAME_USER_REGISTRATION + " (" +
                COL_14 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_15 + " TEXT, " +
                COL_16 + " TEXT UNIQUE, " +
                COL_17 + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase DB, int oldVersion, int newVersion) {
        DB.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        DB.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME_USER_REGISTRATION);
        onCreate(DB);
    }

    // Insert booking method
    public boolean insertBooking(String roomType, String checkIn, String checkOut, String services, double totalPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COL_2, roomType);
        cv.put(COL_3, checkIn);
        cv.put(COL_4, checkOut);
        cv.put(COL_5, services);
        cv.put(COL_6, totalPrice);

        long result = db.insert(TABLE_NAME, null, cv);
        return result != -1;
    }

    // Update booking method
    public boolean updateBooking(int id, String roomType, String checkIn, String checkOut, String services, double totalPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COL_2, roomType);
        cv.put(COL_3, checkIn);
        cv.put(COL_4, checkOut);
        cv.put(COL_5, services);
        cv.put(COL_6, totalPrice);

        int result = db.update(TABLE_NAME, cv, COL_1 + " = ?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    // Insert new registered user
    public long insertRegisteredUser(String name, String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_15, name);
        values.put(COL_16, username);
        values.put(COL_17, password);
        return db.insert(TABLE_NAME_USER_REGISTRATION, null, values);
    }

    // Check login credentials
    public boolean checkUserCredentials(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME_USER_REGISTRATION +
                " WHERE " + COL_16 + " = ? AND " + COL_17 + " = ?", new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Get name by username
    public String getNameByUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COL_15 + " FROM " + TABLE_NAME_USER_REGISTRATION +
                " WHERE " + COL_16 + " = ?", new String[]{username});
        if (cursor.moveToFirst()) {
            String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_15));
            cursor.close();
            return name;
        }
        cursor.close();
        return "Guest";
    }

    // Delete booking method
    public boolean deleteBooking(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_NAME, COL_1 + " = ?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    // Get all bookings method
    public Cursor getAllBookings() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    // Get latest booking
    public Cursor getLatestBooking() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY " + COL_1 + " DESC LIMIT 1", null);
    }

    public Cursor getBookingHistory() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY CheckIn DESC", null);
    }
}
