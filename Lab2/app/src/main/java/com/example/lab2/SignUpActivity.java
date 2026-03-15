package com.example.lab2;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    EditText edtUsername, edtPassword, edtConfirm;
    Button btnSignUp, btnBack;
    TextView txtSignIn;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        edtConfirm = findViewById(R.id.edtConfirm);
        btnSignUp = findViewById(R.id.btnSignUp);
        btnBack = findViewById(R.id.btnBack);
        txtSignIn = findViewById(R.id.txtSignIn);

        prefs = getSharedPreferences("ACCOUNT", MODE_PRIVATE);

        btnSignUp.setOnClickListener(v -> {
            String user = edtUsername.getText().toString().trim();
            String pass = edtPassword.getText().toString().trim();
            String confirm = edtConfirm.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "Không được để trống", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!pass.equals(confirm)) {
                Toast.makeText(this, "Password không khớp", Toast.LENGTH_SHORT).show();
                return;
            }

            prefs.edit()
                    .putString("username", user)
                    .putString("password", pass)
                    .apply();

            Toast.makeText(this, "Tạo tài khoản thành công", Toast.LENGTH_SHORT).show();
            finish();
        });

        txtSignIn.setOnClickListener(v -> finish());
        
        btnBack.setOnClickListener(v -> finish());
    }
}
