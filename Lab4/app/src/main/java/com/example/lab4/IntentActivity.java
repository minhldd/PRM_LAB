package com.example.lab4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class IntentActivity extends AppCompatActivity {


    TextView txtResult;
    String food = "", drink = "";
    int foodPrice = 0;
    int drinkPrice = 0;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main1);
        btnBack = findViewById(R.id.btnBack);
        txtResult = findViewById(R.id.txtResult);

        findViewById(R.id.btnFood).setOnClickListener(v -> {
            startActivityForResult(new Intent(this, FoodActivity.class), 1);
        });

        findViewById(R.id.btnDrink).setOnClickListener(v -> {
            startActivityForResult(new Intent(this, DrinkActivity.class), 2);
        });
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(IntentActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null) {
            String name = data.getStringExtra("name");
            int price = data.getIntExtra("price", 0);

            if (requestCode == 1) {
                food = name;
                foodPrice = price;
            }

            if (requestCode == 2) {
                drink = name;
                drinkPrice = price;
            }

            String result = "";

            if (!food.isEmpty()) {
                result += food + " (" + foodPrice + "đ)";
            }

            if (!drink.isEmpty()) {
                result += " - " + drink + " (" + drinkPrice + "đ)";
            }

            txtResult.setText(result);
        }

    }
}
