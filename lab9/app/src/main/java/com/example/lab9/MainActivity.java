package com.example.lab9;

import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements CongViecAdapter.TaskActionListener {

    private Database database;
    private ArrayList<CongViec> congViecs;
    private CongViecAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle(R.string.title_lab9);
        setSupportActionBar(toolbar);

        ListView lvCongViec = findViewById(R.id.lvCongViec);
        database = new Database(this);
        congViecs = new ArrayList<>();
        adapter = new CongViecAdapter(this, R.layout.dong_cong_viec, congViecs, this);
        lvCongViec.setAdapter(adapter);
        lvCongViec.setEmptyView(createEmptyView());

        getDataCongViec();
    }

    private View createEmptyView() {
        android.widget.TextView emptyView = new android.widget.TextView(this);
        emptyView.setText(R.string.empty_tasks);
        emptyView.setTextSize(18f);
        emptyView.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        emptyView.setPadding(32, 64, 32, 32);
        ((android.view.ViewGroup) findViewById(R.id.main)).addView(emptyView);
        return emptyView;
    }

    private void getDataCongViec() {
        congViecs.clear();
        Cursor cursor = database.getAllCongViec();
        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String tenCongViec = cursor.getString(1);
            String noiDung = cursor.getString(2);
            congViecs.add(new CongViec(id, tenCongViec, noiDung));
        }
        cursor.close();
        adapter.notifyDataSetChanged();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.add_congviec, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menuAddTask) {
            dialogThem();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void dialogThem() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_them_cong_viec, null);
        EditText edtTaskName = dialogView.findViewById(R.id.edtTaskName);
        EditText edtTaskContent = dialogView.findViewById(R.id.edtTaskContent);

        AlertDialog addDialog = new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_add_title)
                .setView(dialogView)
                .setPositiveButton(R.string.btn_add, null)
                .setNegativeButton(R.string.btn_cancel, (dialogInterface, which) -> dialogInterface.dismiss())
                .create();

        addDialog.show();

        addDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String tenCongViec = edtTaskName.getText().toString().trim();
            String noiDung = edtTaskContent.getText().toString().trim();
            if (tenCongViec.isEmpty()) {
                Toast.makeText(this, R.string.validation_task_name, Toast.LENGTH_SHORT).show();
                return;
            }
            database.insertCongViec(tenCongViec, noiDung);
            getDataCongViec();
            Toast.makeText(this, R.string.toast_task_added, Toast.LENGTH_SHORT).show();
            addDialog.dismiss();
        });
    }

    @Override
    public void onEdit(CongViec congViec) {
        dialogSua(congViec);
    }

    @Override
    public void onDelete(CongViec congViec) {
        xacNhanXoa(congViec);
    }

    private void dialogSua(CongViec congViec) {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_sua_cong_viec, null);
        EditText edtTaskName = dialogView.findViewById(R.id.edtTaskNameEdit);
        EditText edtTaskContent = dialogView.findViewById(R.id.edtTaskContentEdit);

        edtTaskName.setText(congViec.getTenCongViec());
        edtTaskContent.setText(congViec.getNoiDung());

        AlertDialog editDialog = new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_edit_title)
                .setView(dialogView)
                .setPositiveButton(R.string.btn_update, null)
                .setNegativeButton(R.string.btn_cancel, (dialogInterface, which) -> dialogInterface.dismiss())
                .create();

        editDialog.show();
        editDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String tenCongViec = edtTaskName.getText().toString().trim();
            String noiDung = edtTaskContent.getText().toString().trim();
            if (tenCongViec.isEmpty()) {
                Toast.makeText(this, R.string.validation_task_name, Toast.LENGTH_SHORT).show();
                return;
            }
            database.updateCongViec(congViec.getId(), tenCongViec, noiDung);
            getDataCongViec();
            Toast.makeText(this, R.string.toast_task_updated, Toast.LENGTH_SHORT).show();
            editDialog.dismiss();
        });
    }

    private void xacNhanXoa(CongViec congViec) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_title)
                .setMessage(R.string.delete_message)
                .setPositiveButton(R.string.btn_delete, (dialogInterface, which) -> {
                    database.deleteCongViec(congViec.getId());
                    getDataCongViec();
                    Toast.makeText(this, R.string.toast_task_deleted, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.btn_cancel, (dialogInterface, which) -> dialogInterface.dismiss())
                .show();
    }
}
