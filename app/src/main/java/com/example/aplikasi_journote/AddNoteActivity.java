package com.example.aplikasi_journote;


import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.Button;
import android.widget.Toast;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;

public class AddNoteActivity extends AppCompatActivity {

    EditText editIsi;
    RadioGroup radioMood;
    Button btnSimpan;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);
        db = new DatabaseHelper(this);

        editIsi = findViewById(R.id.editIsi);
        radioMood = findViewById(R.id.radioMood);
        btnSimpan = findViewById(R.id.btnSimpan);

        Intent intent = getIntent();
        boolean editMode = intent.getBooleanExtra("EDIT_MODE", false);

        if (editMode) {
            int noteId = intent.getIntExtra("NOTE_ID", -1);
            String isiLama = intent.getStringExtra("ISI_LAMA");
            String moodLama = intent.getStringExtra("MOOD_LAMA");

            editIsi.setText(isiLama);

            if (moodLama.contains("😊")) radioMood.check(R.id.moodSenang);
            else if (moodLama.contains("😐")) radioMood.check(R.id.moodBiasa);
            else if (moodLama.contains("😢")) radioMood.check(R.id.moodSedih);
            else if (moodLama.contains("😠")) radioMood.check(R.id.moodMarah);

            btnSimpan.setText("Update");

            btnSimpan.setOnClickListener(v -> {
                String isi = editIsi.getText().toString();
                if (isi.isEmpty() || radioMood.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(this, "Lengkapi semua isian!", Toast.LENGTH_SHORT).show();
                    return;
                }
                String mood = ((RadioButton) findViewById(radioMood.getCheckedRadioButtonId())).getText().toString();
                db.getWritableDatabase().execSQL("UPDATE " + DatabaseHelper.TABLE_NAME +
                                " SET isi_catatan = ?, mood_pengguna = ? WHERE " + DatabaseHelper.COLUMN_ID + " = ?",
                        new String[]{isi, mood, String.valueOf(noteId)});
                finish();
            });
        } else {
            // Mode tambah baru tetap seperti sebelumnya
            btnSimpan.setOnClickListener(v -> {
                String isi = editIsi.getText().toString();
                if (isi.isEmpty() || radioMood.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(this, "Lengkapi semua isian!", Toast.LENGTH_SHORT).show();
                    return;
                }
                String mood = ((RadioButton) findViewById(radioMood.getCheckedRadioButtonId())).getText().toString();
                String tanggal = new SimpleDateFormat("yyyy-MM-dd").format(new Date());

                db.getWritableDatabase().execSQL("INSERT INTO " + DatabaseHelper.TABLE_NAME +
                                " (tanggal, isi_catatan, mood_pengguna) VALUES (?, ?, ?)",
                        new String[]{tanggal, isi, mood});
                finish();
            });
        }
    }
}