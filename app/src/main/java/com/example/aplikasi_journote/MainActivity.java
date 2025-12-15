package com.example.aplikasi_journote;

import android.app.*;
import android.content.*;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper db;
    ListView listView;
    Button btnAdd;
    ArrayList<NoteModel> notes;
    ArrayAdapter<String> adapter;
    ArrayList<String> notePreviews;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        db = new DatabaseHelper(this);

        listView = findViewById(R.id.listViewNotes);
        btnAdd = findViewById(R.id.btnAddNote);

        loadNotes();

        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddNoteActivity.class));
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(MainActivity.this, NoteDetailActivity.class);
            intent.putExtra("NOTE_ID", notes.get(position).id);
            startActivity(intent);
        });
    }

    private void loadNotes() {
        notes = new ArrayList<>();
        notePreviews = new ArrayList<>();

        Cursor cursor = db.getReadableDatabase().rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_NAME + " ORDER BY " + DatabaseHelper.COLUMN_ID + " DESC", null);
        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String tanggal = cursor.getString(1);
            String isi = cursor.getString(2);
            String mood = cursor.getString(3);
            notes.add(new NoteModel(id, tanggal, isi, mood));
            notePreviews.add(tanggal + " | " + isi.substring(0, Math.min(isi.length(), 20)) + "...");
        }
        cursor.close();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, notePreviews);
        listView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }
}