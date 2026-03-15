package com.example.lab2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CaculatorActivity extends AppCompatActivity {

    EditText edtSo1, edtSo2;
    TextView tvKetQua;
    Button btnCong, btnTru, btnNhan, btnChia, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.caculator);

        edtSo1 = findViewById(R.id.edtSo1);
        edtSo2 = findViewById(R.id.edtSo2);
        tvKetQua = findViewById(R.id.tvKetQua);

        btnCong = findViewById(R.id.btnCong);
        btnTru = findViewById(R.id.btnTru);
        btnNhan = findViewById(R.id.btnNhan);
        btnChia = findViewById(R.id.btnChia);
        btnBack = findViewById(R.id.btnBack);

        btnCong.setOnClickListener(v -> tinhToan("+"));
        btnTru.setOnClickListener(v -> tinhToan("-"));
        btnNhan.setOnClickListener(v -> tinhToan("*"));
        btnChia.setOnClickListener(v -> tinhToan("/"));
        
        btnBack.setOnClickListener(v -> finish());
    }

    private void tinhToan(String phepToan) {
        if (edtSo1.getText().toString().isEmpty()
                || edtSo2.getText().toString().isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ 2 số", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double a = Double.parseDouble(edtSo1.getText().toString());
            double b = Double.parseDouble(edtSo2.getText().toString());
            double kq = 0;

            switch (phepToan) {
                case "+":
                    kq = a + b;
                    break;
                case "-":
                    kq = a - b;
                    break;
                case "*":
                    kq = a * b;
                    break;
                case "/":
                    if (b == 0) {
                        Toast.makeText(this, "Không thể chia cho 0", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    kq = a / b;
                    break;
            }

            tvKetQua.setText("Kết quả: " + kq);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Định dạng số không hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }
}
