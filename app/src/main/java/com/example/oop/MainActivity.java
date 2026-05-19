package com.example.oop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Button btnAddNote, btnBrowseNotes, btnFetchApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAddNote = findViewById(R.id.addBtn);
        btnBrowseNotes = findViewById(R.id.browseBtn);
        btnFetchApi = findViewById(R.id.fetchApiBtn);

        btnAddNote.setOnClickListener(v -> startActivity(new Intent(this, AddNoteActivity.class)));


        btnBrowseNotes.setOnClickListener(v -> {
            Intent intent = new Intent(this, BrowseNoteActivity.class);
            intent.putExtra("MODE", "LOCAL");
            startActivity(intent);
        });


        btnFetchApi.setOnClickListener(v -> {
            Intent intent = new Intent(this, BrowseNoteActivity.class);
            intent.putExtra("MODE", "API");
            startActivity(intent);
        });
    }
}