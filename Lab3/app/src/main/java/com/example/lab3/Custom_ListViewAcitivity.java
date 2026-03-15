package com.example.lab3;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class Custom_ListViewAcitivity extends AppCompatActivity {

    ListView listView;
    Button btnAdd, btnEdit, btnDelete, btnBack;

    ArrayList<Fruit> list;
    FruitAdapter adapter;
    int selectedIndex = -1;

    // Biến lưu trữ Uri hoặc Resource ID tạm thời
    private String currentSelectedUri = null;
    private int currentSelectedResId = R.drawable.fruit;
    private ImageView imgDialogTemp; // Để cập nhật ảnh ngay lập tức khi chọn xong

    // Launcher để mở Gallery
    private final ActivityResultLauncher<Intent> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Uri imageUri = result.getData().getData();
                    if (imageUri != null) {
                        // Cấp quyền đọc lâu dài cho Uri (để ảnh không bị mất khi khởi động lại app)
                        getContentResolver().takePersistableUriPermission(imageUri,
                                Intent.FLAG_GRANT_READ_URI_PERMISSION);

                        currentSelectedUri = imageUri.toString();
                        currentSelectedResId = 0;
                        if (imgDialogTemp != null) {
                            imgDialogTemp.setImageURI(imageUri);
                        }
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.custom_listview);

        listView = findViewById(R.id.listView);
        btnAdd = findViewById(R.id.btnAdd);
        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);

        list = new ArrayList<>();
        list.add(new Fruit(R.drawable.banana, "Chuối tiêu", "Chuối tiêu Long An"));
        list.add(new Fruit(R.drawable.dragon, "Thanh Long", "Thanh long ruột đỏ"));
        list.add(new Fruit(R.drawable.orange, "Cam vàng", "Cam vàng nhập khẩu"));
        list.add(new Fruit(R.drawable.watermelon, "Dưa hấu", "Dưa hấu Tiền Giang"));
        list.add(new Fruit(R.drawable.strawberry, "Dâu tây", "Dâu tây Đà Lạt"));

        adapter = new FruitAdapter(this, list);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
            adapter.setSelectedIndex(position);
        });

        btnAdd.setOnClickListener(v -> showFruitDialog(null));

        btnEdit.setOnClickListener(v -> {
            if (selectedIndex == -1) {
                toast("Chọn sản phẩm cần sửa");
                return;
            }
            showFruitDialog(list.get(selectedIndex));
        });

        btnDelete.setOnClickListener(v -> {
            if (selectedIndex == -1) {
                toast("Chọn sản phẩm cần xóa");
                return;
            }
            new AlertDialog.Builder(this)
                    .setTitle("Xác nhận")
                    .setMessage("Xóa " + list.get(selectedIndex).getTitle() + "?")
                    .setPositiveButton("Xóa", (d, w) -> {
                        list.remove(selectedIndex);
                        adapter.setSelectedIndex(-1);
                        selectedIndex = -1;
                        adapter.notifyDataSetChanged();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });

        if (btnBack != null) btnBack.setOnClickListener(v -> finish());
    }

    private void showFruitDialog(Fruit fruit) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_fruit, null);
        builder.setView(view);

        TextView tvTitle = view.findViewById(R.id.tvDialogTitle);
        EditText edtTitle = view.findViewById(R.id.edtDialogTitle);
        EditText edtDesc = view.findViewById(R.id.edtDialogDesc);
        imgDialogTemp = view.findViewById(R.id.imgDialogFruit);

        if (fruit != null) {
            tvTitle.setText("Chỉnh sửa trái cây");
            edtTitle.setText(fruit.getTitle());
            edtDesc.setText(fruit.getDesc());
            if (fruit.getImageUri() != null) {
                imgDialogTemp.setImageURI(Uri.parse(fruit.getImageUri()));
                currentSelectedUri = fruit.getImageUri();
                currentSelectedResId = 0;
            } else {
                imgDialogTemp.setImageResource(fruit.getImage());
                currentSelectedResId = fruit.getImage();
                currentSelectedUri = null;
            }
        } else {
            tvTitle.setText("Thêm trái cây mới");
            currentSelectedResId = R.drawable.fruit;
            currentSelectedUri = null;
            imgDialogTemp.setImageResource(currentSelectedResId);
        }

        imgDialogTemp.setOnClickListener(v -> showImageSourceOptions());

        builder.setPositiveButton(fruit != null ? "Cập nhật" : "Thêm", (dialog, which) -> {
            String title = edtTitle.getText().toString().trim();
            String desc = edtDesc.getText().toString().trim();

            if (title.isEmpty()) {
                toast("Vui lòng nhập tên");
                return;
            }

            if (fruit != null) {
                fruit.setTitle(title);
                fruit.setDesc(desc);
                if (currentSelectedUri != null) fruit.setImageUri(currentSelectedUri);
                else fruit.setImage(currentSelectedResId);
            } else {
                if (currentSelectedUri != null) list.add(new Fruit(currentSelectedUri, title, desc));
                else list.add(new Fruit(currentSelectedResId, title, desc));
            }
            adapter.notifyDataSetChanged();
        });

        builder.setNegativeButton("Hủy", null);
        builder.create().show();
    }

    private void showImageSourceOptions() {
        String[] options = {"Chọn từ thư viện ảnh", "Sử dụng ảnh mẫu sẵn có"};
        new AlertDialog.Builder(this)
                .setTitle("Chọn nguồn ảnh")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                        intent.addCategory(Intent.CATEGORY_OPENABLE);
                        intent.setType("image/*");
                        galleryLauncher.launch(intent);
                    } else {
                        showSampleImagePicker();
                    }
                }).show();
    }

    private void showSampleImagePicker() {
        String[] names = {"Chuối", "Thanh Long", "Cam", "Dưa hấu", "Dâu tây"};
        int[] ids = {R.drawable.banana, R.drawable.dragon, R.drawable.orange, R.drawable.watermelon, R.drawable.strawberry};

        new AlertDialog.Builder(this)
                .setTitle("Chọn ảnh mẫu")
                .setItems(names, (dialog, which) -> {
                    currentSelectedResId = ids[which];
                    currentSelectedUri = null;
                    if (imgDialogTemp != null) imgDialogTemp.setImageResource(currentSelectedResId);
                }).show();
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
