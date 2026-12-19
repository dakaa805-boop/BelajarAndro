package com.example.belajar.login;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.belajar.R;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etNama = findViewById(R.id.etRegNama);
        EditText etEmail = findViewById(R.id.etRegEmail);
        EditText etPassword = findViewById(R.id.etRegPassword);
        EditText etRole = findViewById(R.id.etRegRole);
        Button btnDaftar = findViewById(R.id.btnDaftar);
        Button btnIsiCepat = findViewById(R.id.btnIsiCepatDaftar);
        TextView tvHasil = findViewById(R.id.tvHasilDaftar);

        btnIsiCepat.setOnClickListener(v -> {
            etNama.setText("Seniman C-Art");
            etEmail.setText("artist@cart.id");
            etPassword.setText("1234");
            etRole.setText("Seniman");
        });

        btnDaftar.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString();
            String role = etRole.getText().toString().trim();

            if (nama.isEmpty()) {
                etNama.setError("Nama wajib diisi");
                etNama.requestFocus();
                return;
            }
            if (email.isEmpty()) {
                etEmail.setError("Email wajib diisi");
                etEmail.requestFocus();
                return;
            }
            if (password.length() < 4) {
                etPassword.setError("Password minimal 4 karakter");
                etPassword.requestFocus();
                return;
            }
            if (role.isEmpty()) {
                role = "Pembeli";
            }

            String info = "Registrasi berhasil!\n"
                    + "Nama: " + nama + "\n"
                    + "Email: " + email + "\n"
                    + "Peran: " + role;
            tvHasil.setText(info);
            Toast.makeText(this, "Akun C-Art berhasil dibuat", Toast.LENGTH_SHORT).show();
        });
    }
}