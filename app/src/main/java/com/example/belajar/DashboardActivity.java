package com.example.belajar;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.belajar.Toko.PelangganActivity;
import com.example.belajar.login.Login;
import com.example.belajar.login.Profile;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dashboard);

        TextView tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        TextView tvUserMeta = findViewById(R.id.tvUserMeta);
        Button btnOpenProfile = findViewById(R.id.btnOpenProfile);
        Button btnLogoutDashboard = findViewById(R.id.btnLogoutDashboard);
        Button btnOpenCatalog = findViewById(R.id.btnOpenCatalog);
        Button btnOpenTransac = findViewById(R.id.btnOpenTransac);
        Button btnDash = findViewById(R.id.btnDash);

        String name = getIntent().getStringExtra(Login.EXTRA_NAME);
        String username = getIntent().getStringExtra(Login.EXTRA_USERNAME);
        String role = getIntent().getStringExtra(Login.EXTRA_ROLE);

        if (name != null && !name.isEmpty()) {
            tvWelcomeUser.setText("Halo, " + name);
        }

        String displayEmail = (username != null && !username.isEmpty()) ? username : "-";
        String displayRole = (role != null && !role.isEmpty()) ? role : "Artist";
        tvUserMeta.setText("Akun: " + displayEmail + " • Role: " + displayRole);

        btnOpenProfile.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, Profile.class)));

        btnOpenCatalog.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, com.example.belajar.CatalogActivity.class)));

        btnOpenTransac.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, TransactionProgressActivity.class)));

        btnDash.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, PelangganActivity.class)));

        btnLogoutDashboard.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, Login.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}