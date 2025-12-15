package com.example.aplikasi_journote;

import android.content.*;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class NoteDetailActivity extends AppCompatActivity {

    TextView textMood, textTanggal, textIsi;
    Button btnEdit, btnHapus;
    DatabaseHelper db;
    int noteId;
    String isiLama, moodLama;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_detail);
        db = new DatabaseHelper(this);

        textMood = findViewById(R.id.textMood);
        textTanggal = findViewById(R.id.textTanggal);
        textIsi = findViewById(R.id.textIsi);
        btnEdit = findViewById(R.id.btnEdit);
        btnHapus = findViewById(R.id.btnHapus);

        noteId = getIntent().getIntExtra("NOTE_ID", -1);

        loadNote();

        btnHapus.setOnClickListener(v -> konfirmasiHapus());

        btnEdit.setOnClickListener(v -> bukaEdit());
    }

    private void loadNote() {
        Cursor cursor = db.getReadableDatabase().rawQuery(
                "SELECT * FROM " + DatabaseHelper.TABLE_NAME + " WHERE " + DatabaseHelper.COLUMN_ID + " = ?",
                new String[]{String.valueOf(noteId)});

        if (cursor.moveToFirst()) {
            String tanggal = cursor.getString(1);
            isiLama = cursor.getString(2);
            moodLama = cursor.getString(3);

            textTanggal.setText(tanggal);
            textIsi.setText(isiLama);
            textMood.setText(moodLama);
        }
        cursor.close();
    }

    private void konfirmasiHapus() {
        new AlertDialog.Builder(this)
                .setTitle("Hapus Catatan")
                .setMessage("Yakin ingin menghapus catatan ini?")
                .setPositiveButton("Hapus", (dialog, which) -> {
                    db.getWritableDatabase().execSQL("DELETE FROM " + DatabaseHelper.TABLE_NAME + " WHERE " + DatabaseHelper.COLUMN_ID + " = ?",
                            new String[]{String.valueOf(noteId)});
                    finish();
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void bukaEdit() {
        Intent intent = new Intent(this, AddNoteActivity.class);
        intent.putExtra("EDIT_MODE", true);
        intent.putExtra("NOTE_ID", noteId);
        intent.putExtra("ISI_LAMA", isiLama);
        intent.putExtra("MOOD_LAMA", moodLama);
        startActivity(intent);
        finish();
    }
}
