package com.example.lab4;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Second2Activity extends AppCompatActivity {
    TextView txtKetQua;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acticity_2second);
        btnBack = findViewById(R.id.btnBack);
        txtKetQua = (TextView) findViewById(R.id.textViewKetQua);
        //nhan du lieu tu main
        Intent intent = getIntent();
        String noiDung = intent.getStringExtra("Du lieu");
        txtKetQua.setText(noiDung);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Second2Activity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });
    }
}
