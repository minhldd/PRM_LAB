package com.example.lab2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class RandomNumberActivity extends AppCompatActivity {

    EditText edtMin, edtMax;
    TextView tvResult;
    Button btnGenerate, btnBack;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.random_number);

        edtMin = findViewById(R.id.edtMin);
        edtMax = findViewById(R.id.edtMax);
        tvResult = findViewById(R.id.tvResult);
        btnGenerate = findViewById(R.id.btnGenerate);
        btnBack = findViewById(R.id.btnBack);

        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (edtMin.getText().toString().isEmpty()
                        || edtMax.getText().toString().isEmpty()) {
                    Toast.makeText(RandomNumberActivity.this,
                            "Please enter Min and Max",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                int min = Integer.parseInt(edtMin.getText().toString());
                int max = Integer.parseInt(edtMax.getText().toString());

                if (min > max) {
                    Toast.makeText(RandomNumberActivity.this,
                            "Min must be less than Max",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                Random random = new Random();
                int result = random.nextInt(max - min + 1) + min;

                tvResult.setText(String.valueOf(result));
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
