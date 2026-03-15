package com.example.lab4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class DrinkActivity extends AppCompatActivity {

    ListView listView;
    Button btnOrder;
    DrinkAdapter adapter;
    ArrayList<Drink> list;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_drink);

        listView = findViewById(R.id.listViewDrink);
        btnOrder = findViewById(R.id.btnOrderDrink);

        list = new ArrayList<>();
        list.add(new Drink(R.drawable.pepsi, "Pepsi", "Nước ngọt có gas", 15000));
        list.add(new Drink(R.drawable.heineken, "Heineken", "Bia Hà Lan", 25000));
        list.add(new Drink(R.drawable.tiger, "Tiger", "Bia Tiger", 23000));
        list.add(new Drink(R.drawable.saigondo, "Sài gòn Đỏ", "Bia Sài Gòn", 20000));

        adapter = new DrinkAdapter(this, list);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) ->
                adapter.setSelectedIndex(position)
        );

        btnOrder.setOnClickListener(v -> {
            Drink d = adapter.getSelectedDrink();
            if (d == null) {
                Toast.makeText(this, "Vui lòng chọn đồ uống", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent i = new Intent();
            i.putExtra("name", d.getName());
            i.putExtra("price", d.getPrice());
            setResult(RESULT_OK, i);
            finish();
        });
    }
}

