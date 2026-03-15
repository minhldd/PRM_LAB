package com.example.lab4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
public class FoodActivity extends AppCompatActivity {

    ListView listView;
    Button btnOrder;
    FoodAdapter adapter;
    ArrayList<Food> list;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_food);

        listView = findViewById(R.id.listViewFood);
        btnOrder = findViewById(R.id.btnOrderFood);

        list = new ArrayList<>();
        list.add(new Food(R.drawable.pho, "Phở Hà Nội", "Phở bò truyền thống", 30000));
        list.add(new Food(R.drawable.bunbo, "Bún Bò Huế", "Bún bò cay", 35000));
        list.add(new Food(R.drawable.miquang, "Mì Quảng", "Mì Quảng đặc sản", 30000));
        list.add(new Food(R.drawable.hutieu, "Hủ Tiếu Sài Gòn", "Hủ tiếu khô", 28000));

        adapter = new FoodAdapter(this, list);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) ->
                adapter.setSelectedIndex(position)
        );

        btnOrder.setOnClickListener(v -> {
            Food f = adapter.getSelectedFood();
            if (f == null) {
                Toast.makeText(this, "Vui lòng chọn món ăn", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent i = new Intent();
            i.putExtra("name", f.getName());
            i.putExtra("price", f.getPrice());
            setResult(RESULT_OK, i);
            finish();
        });
    }
}
