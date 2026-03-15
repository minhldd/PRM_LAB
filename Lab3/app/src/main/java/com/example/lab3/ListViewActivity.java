package com.example.lab3;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ListViewActivity extends AppCompatActivity {

    EditText edtMonHoc;
    Button btnAdd, btnEdit, btnDelete, btnBack;
    android.widget.ListView lvMonHoc;

    ArrayList<String> arrayCourse;
    ArrayAdapter adapter;

    int vitri = -1; // lưu vị trí item đang chọn

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.listview);

        // Ánh xạ
        edtMonHoc = findViewById(R.id.edtMonHoc);
        btnAdd = findViewById(R.id.btnAdd);
        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);
        btnBack = findViewById(R.id.btnBack);
        lvMonHoc = findViewById(R.id.ListViewMonHoc);

        // Data
        arrayCourse = new ArrayList<>();
        arrayCourse.add("Android");
        arrayCourse.add("PHP");
        arrayCourse.add("iOS");

        adapter = new ArrayAdapter(
                ListViewActivity.this,
                android.R.layout.simple_list_item_1,
                arrayCourse
        );
        lvMonHoc.setAdapter(adapter);

        // Click chọn item
        lvMonHoc.setOnItemClickListener((parent, view, position, id) -> {
            vitri = position;
            edtMonHoc.setText(arrayCourse.get(position));
        });

        // ADD
        btnAdd.setOnClickListener(v -> {
            String mon = edtMonHoc.getText().toString().trim();
            if (mon.isEmpty()) {
                Toast.makeText(this, "Chưa nhập môn học", Toast.LENGTH_SHORT).show();
                return;
            }
            arrayCourse.add(mon);
            adapter.notifyDataSetChanged();
            edtMonHoc.setText("");
        });

        // EDIT
        btnEdit.setOnClickListener(v -> {
            if (vitri == -1) {
                Toast.makeText(this, "Chưa chọn môn cần sửa", Toast.LENGTH_SHORT).show();
                return;
            }
            arrayCourse.set(vitri, edtMonHoc.getText().toString());
            adapter.notifyDataSetChanged();
        });

        // DELETE
        btnDelete.setOnClickListener(v -> {
            if (vitri == -1) {
                Toast.makeText(this, "Chưa chọn môn cần xóa", Toast.LENGTH_SHORT).show();
                return;
            }
            arrayCourse.remove(vitri);
            adapter.notifyDataSetChanged();
            edtMonHoc.setText("");
            vitri = -1;
        });

        // BACK
        btnBack.setOnClickListener(v -> finish());
    }
}