package com.example.aplikasi_journote;

public class NoteModel {
    int id;
    String tanggal;
    String isi;
    String mood;

    public NoteModel(int id, String tanggal, String isi, String mood) {
        this.id = id;
        this.tanggal = tanggal;
        this.isi = isi;
        this.mood = mood;
    }
}

