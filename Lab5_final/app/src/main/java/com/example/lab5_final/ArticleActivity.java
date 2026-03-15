package com.example.lab5_final;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ArticleActivity extends AppCompatActivity implements ArticleAdapter.OnItemClick {

    RecyclerView recyclerView;
    ArticleAdapter adapter;
    ArrayList<Article> articleList;
    Button btnAdd, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_article);

        btnBack = findViewById(R.id.btnBack);
        recyclerView = findViewById(R.id.recyclerView);
        btnAdd = findViewById(R.id.btnAdd);

        articleList = new ArrayList<>();

        // Dữ liệu mẫu ban đầu
        articleList.add(new Article(
                "ListView trong Android",
                "ListView trong Android là một thành phần dùng để hiển thị nhiều mục",
                "Android"
        ));
        articleList.add(new Article(
                "Xử lý sự kiện trong iOS",
                "Xử lý sự kiện trong iOS. Sau khi bạn đã biết cách thiết kế giao diện",
                "iOS"
        ));

        // Khởi tạo adapter với list và listener là 'this'
        adapter = new ArticleAdapter(articleList, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Thêm mới Item
        btnAdd.setOnClickListener(v -> showAddDialog());
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    // ================== ADD ==================
    private void showAddDialog() {
        View view = LayoutInflater.from(this)
                .inflate(R.layout.dialog_article, null);

        EditText edtTitle = view.findViewById(R.id.edtTitle);
        EditText edtDesc = view.findViewById(R.id.edtDesc);
        EditText edtCategory = view.findViewById(R.id.edtCategory);

        new AlertDialog.Builder(this)
                .setTitle("Thêm bài viết")
                .setView(view)
                .setPositiveButton("Thêm", (dialog, which) -> {
                    String title = edtTitle.getText().toString().trim();
                    String desc = edtDesc.getText().toString().trim();
                    String category = edtCategory.getText().toString().trim();

                    if (!title.isEmpty() && !desc.isEmpty() && !category.isEmpty()) {
                        articleList.add(new Article(title, desc, category));
                        adapter.notifyItemInserted(articleList.size() - 1);
                        recyclerView.scrollToPosition(articleList.size() - 1);
                    } else {
                        Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    @Override
    public void onEdit(int position) {
        Article article = articleList.get(position);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_article, null);

        EditText edtTitle = view.findViewById(R.id.edtTitle);
        EditText edtDesc = view.findViewById(R.id.edtDesc);
        EditText edtCategory = view.findViewById(R.id.edtCategory);

        // Đổ dữ liệu cũ vào dialog
        edtTitle.setText(article.getTitle());
        edtDesc.setText(article.getDescription());
        edtCategory.setText(article.getType());

        new AlertDialog.Builder(this)
                .setTitle("Sửa bài viết")
                .setView(view)
                .setPositiveButton("Cập nhật", (dialog, which) -> {
                    String title = edtTitle.getText().toString().trim();
                    String desc = edtDesc.getText().toString().trim();
                    String category = edtCategory.getText().toString().trim();

                    if (!title.isEmpty() && !desc.isEmpty() && !category.isEmpty()) {
                        article.setTitle(title);
                        article.setDescription(desc);
                        article.setType(category);
                        adapter.notifyItemChanged(position);
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    @Override
    public void onDelete(int position) {
        new AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa")
                .setMessage("Bạn có chắc chắn muốn xóa bài viết này không?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    articleList.remove(position);
                    adapter.notifyItemRemoved(position);
                    adapter.notifyItemRangeChanged(position, articleList.size());
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}
