package com.example.oop;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class AddNoteActivity extends AppCompatActivity {
    private EditText etTitle, etContent;
    private Spinner spinnerUser; // ตัวแปรสำหรับเลือก Owner (User)
    private Button btnSave;
    private AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        // 1. ผูก ID ตัวแปรให้ตรงกับหน้า UI
        etTitle = findViewById(R.id.editTitle);
        etContent = findViewById(R.id.editContent);
        spinnerUser = findViewById(R.id.userSpinner);
        btnSave = findViewById(R.id.saveButton);

        database = AppDatabase.getInstance(this);

        // 2. ใส่ข้อมูลรายชื่อจำลองเข้าไปใน Spinner ทันทีที่เปิดหน้านี้ขึ้นมา (จะได้ไม่ว่างเปล่า)
        setupUserSpinner();

        // 3. ฟังก์ชันเมื่อกดปุ่มบันทึก
        if (btnSave != null) {
            btnSave.setOnClickListener(v -> {
                String title = etTitle.getText().toString().trim();
                String content = etContent.getText().toString().trim();

                // ดึงชื่อผู้ใช้ที่เลือกจาก Spinner
                String selectedUser = (spinnerUser != null && spinnerUser.getSelectedItem() != null)
                        ? spinnerUser.getSelectedItem().toString() : "Unknown User";

                if (!title.isEmpty() && !content.isEmpty()) {
                    // สร้าง Object ตามหลัก OOP โดยใช้ TextNote
                    Note newNote = new TextNote(title, content);

                    // สร้าง User object จำลองขึ้นมาเพื่อใช้กับ Mapper
                    User owner = new StudentUser(selectedUser, selectedUser.toLowerCase() + "@example.com", "STD001");
                    NoteEntity entity = NoteMapper.toEntity(newNote, owner);

                    // บันทึกลง Room Database (ใช้ Thread แยกเพื่อไม่ให้แอปค้าง)
                    new Thread(() -> {
                        if (entity != null) {
                            database.noteDao().insert(entity);
                            runOnUiThread(() -> {
                                Toast.makeText(AddNoteActivity.this, "บันทึกโน้ตของ " + selectedUser + " เรียบร้อย!", Toast.LENGTH_SHORT).show();
                                finish(); // ปิดหน้านี้เพื่อกลับหน้าหลัก
                            });
                        }
                    }).start();

                } else {
                    Toast.makeText(AddNoteActivity.this, "กรุณากรอกหัวข้อและเนื้อหาให้ครบถ้วน", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    // ฟังก์ชันสร้างรายชื่อผู้ใช้ใส่ในกล่อง Spinner
    private void setupUserSpinner() {
        if (spinnerUser != null) {
            List<String> users = new ArrayList<>();
            users.add("Gino");           // ใส่ชื่อคุณกิโน่เข้าไป
            users.add("Admin");          // ชื่อสมมติอื่นๆ
            users.add("Guest User");

            // ตัวสร้างและจัดรูปแบบหน้าตาตัวเลือกให้กับ Spinner
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_spinner_item, users);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

            // สั่งให้ Spinner นำรายชื่อไปใช้งาน
            spinnerUser.setAdapter(adapter);
        }
    }
}