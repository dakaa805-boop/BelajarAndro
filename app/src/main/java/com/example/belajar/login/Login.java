package com.example.belajar.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.belajar.DashboardActivity;
import com.example.belajar.R;

public class Login extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin, btnProfile;
    TextView tvForgotPassword, tvRegister, tvHasiLogin;

    public static final String EXTRA_NAME = "extra_name";
    public static final String EXTRA_USERNAME = "extra_username";
    public static final String EXTRA_ROLE = "extra_role";

    private static final String USERNAME_DEMO = "d@gmail.com";
    private static final String PASSWORD_DEMO = "1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnProfile = findViewById(R.id.btnprofile);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        tvRegister = findViewById(R.id.tvRegister);
        tvHasiLogin = findViewById(R.id.tvHasiLogin);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString();

            if (email.isEmpty()) {
                etEmail.setError("Email wajib diisi");
                etEmail.requestFocus();
                return;
            }

            if (password.isEmpty()) {
                etPassword.setError("Password wajib diisi");
                etPassword.requestFocus();
                return;
            }

            if (USERNAME_DEMO.equals(email) && PASSWORD_DEMO.equals(password)) {
                tvHasiLogin.setText("Status: Login Berhasil");
                Toast.makeText(this, "Selamat datang di C-Art!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(Login.this, DashboardActivity.class);
                intent.putExtra(EXTRA_USERNAME, email);
                intent.putExtra(EXTRA_NAME, "C-Art Artist");
                intent.putExtra(EXTRA_ROLE, "Artist");
                startActivity(intent);
                finish();
            } else {
                etPassword.setError("Email atau password salah");
                tvHasiLogin.setText("Status: Login Gagal");
                Toast.makeText(this, "Email atau password salah!", Toast.LENGTH_SHORT).show();
            }
        });

        btnProfile.setOnClickListener(v ->
                startActivity(new Intent(Login.this, Profile.class)));

        tvForgotPassword.setOnClickListener(v ->
                Toast.makeText(this, "Fitur reset password segera hadir di C-Art", Toast.LENGTH_SHORT).show());

        tvRegister.setOnClickListener(v ->
                startActivity(new Intent(Login.this, RegisterActivity.class)));
    }
}