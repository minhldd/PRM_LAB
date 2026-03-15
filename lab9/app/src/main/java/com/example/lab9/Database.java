package com.example.lab9;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class Database extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "congviec.sqlite";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "CongViec";

    public Database(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " (" +
                "Id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "TenCV TEXT NOT NULL, " +
                "NoiDung TEXT)");

        db.execSQL("INSERT INTO " + TABLE_NAME + " (TenCV, NoiDung) VALUES " +
                "('Hoc Android', 'Hoan thanh bai tap SQLite')," +
                "('Di sieu thi', 'Mua them do dung can thiet')," +
                "('On tap', 'Doc lai bai truoc khi nop')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public Cursor getAllCongViec() {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY Id DESC", null);
    }

    public long insertCongViec(String tenCongViec, String noiDung) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("TenCV", tenCongViec);
        values.put("NoiDung", noiDung);
        return db.insert(TABLE_NAME, null, values);
    }

    public int updateCongViec(int id, String tenCongViec, String noiDung) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("TenCV", tenCongViec);
        values.put("NoiDung", noiDung);
        return db.update(TABLE_NAME, values, "Id = ?", new String[]{String.valueOf(id)});
    }

    public int deleteCongViec(int id) {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete(TABLE_NAME, "Id = ?", new String[]{String.valueOf(id)});
    }
}
