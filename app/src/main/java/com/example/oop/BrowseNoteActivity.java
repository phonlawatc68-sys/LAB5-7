package com.example.oop;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class BrowseNoteActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_browse_note);


        recyclerView = findViewById(R.id.recyclerView);


        database = AppDatabase.getInstance(this);

        if (recyclerView != null) {

            recyclerView.setLayoutManager(new LinearLayoutManager(this));


            loadNotesFromDatabase();
        } else {
            Toast.makeText(this, "ไม่พบโครงสร้างแสดงผล RecyclerView บนหน้าจอ", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadNotesFromDatabase() {

        new Thread(() -> {

            List<NoteEntity> entities = database.noteDao().getAll();


            List<Note> noteList = new ArrayList<>();
            for (NoteEntity entity : entities) {
                Note note = NoteMapper.fromEntity(entity);
                if (note != null) {
                    noteList.add(note);
                }
            }


            runOnUiThread(() -> {
                if (noteList.isEmpty()) {
                    Toast.makeText(BrowseNoteActivity.this, "ยังไม่มีโน้ตถูกบันทึกไว้ในเครื่องเลยครับ", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(BrowseNoteActivity.this, "โหลดโน้ตสำเร็จ! พบทั้งหมด " + noteList.size() + " รายการ", Toast.LENGTH_SHORT).show();


                    NoteAdapter adapter = new NoteAdapter(noteList);
                    recyclerView.setAdapter(adapter);
                }
            });
        }).start();
    }
}