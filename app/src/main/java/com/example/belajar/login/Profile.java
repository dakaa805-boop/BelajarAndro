package com.example.belajar.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.belajar.R;

public class Profile extends AppCompatActivity {

    EditText etnama, etemail, etnomor;
    TextView tvName, tvEmail, tvSettings, tvAbout, hasil;
    Button btnEditProfile, btnsimpan, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile);

        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        etnama = findViewById(R.id.etnama);
        etemail = findViewById(R.id.etemail);
        etnomor = findViewById(R.id.etnomor);
        tvSettings = findViewById(R.id.tvSettings);
        tvAbout = findViewById(R.id.tvAbout);
        btnEditProfile = findViewById(R.id.btnEditProfile);
        btnsimpan = findViewById(R.id.btnsimpan);
        btnLogout = findViewById(R.id.btnLogout);
        hasil = findViewById(R.id.hasil);

        btnEditProfile.setOnClickListener(v -> {
            etnama.requestFocus();
            Toast.makeText(this, "Silakan ubah data profil di bawah", Toast.LENGTH_SHORT).show();
        });

        btnsimpan.setOnClickListener(v -> {
            String nama = etnama.getText().toString().trim();
            String email = etemail.getText().toString().trim();
            String nomor = etnomor.getText().toString().trim();

            if (nama.isEmpty()) {
                etnama.setError("Nama wajib diisi!");
                etnama.requestFocus();
                return;
            }
            if (email.isEmpty()) {
                etemail.setError("Email wajib diisi!");
                etemail.requestFocus();
                return;
            }
            if (nomor.isEmpty()) {
                etnomor.setError("Nomor HP wajib diisi!");
                etnomor.requestFocus();
                return;
            }

            tvName.setText(nama);
            tvEmail.setText(email);

            String hasilp = "Nama: " + nama
                    + "\nEmail: " + email
                    + "\nNomor HP: " + nomor;
            hasil.setText(hasilp);
            Toast.makeText(this, "Profil tersimpan", Toast.LENGTH_SHORT).show();
        });

        tvSettings.setOnClickListener(v ->
                Toast.makeText(this, "Pengaturan C-Art segera hadir", Toast.LENGTH_SHORT).show());

        tvAbout.setOnClickListener(v ->
                Toast.makeText(this, "C-Art v1.0 • Platform Karya Digital & Non-Digital", Toast.LENGTH_SHORT).show());

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(Profile.this, Login.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}