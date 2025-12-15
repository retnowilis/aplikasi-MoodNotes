package com.example.aplikasi_journote;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.*;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "journote.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_NAME = "catatan";
    public static final String COLUMN_ID = "id_catatan";
    public static final String COLUMN_DATE = "tanggal";
    public static final String COLUMN_CONTENT = "isi_catatan";
    public static final String COLUMN_MOOD = "mood_pengguna";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_DATE + " TEXT," +
                COLUMN_CONTENT + " TEXT," +
                COLUMN_MOOD + " TEXT)";
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }
}
