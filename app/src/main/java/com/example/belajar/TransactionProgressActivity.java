package com.example.belajar;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TransactionProgressActivity extends AppCompatActivity {

    private final StringBuilder logBuilder = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_progress);

        EditText etJudul = findViewById(R.id.etJudulPesanan);
        EditText etTipe = findViewById(R.id.etTipeKarya);
        EditText etNominal = findViewById(R.id.etNominal);
        EditText etProgress = findViewById(R.id.etTahapProgress);
        Button btnSimpan = findViewById(R.id.btnCatatTransaksi);
        TextView tvDaftar = findViewById(R.id.tvDaftarCatatan);

        btnSimpan.setOnClickListener(v -> {
            String judul = etJudul.getText().toString().trim();
            String tipe = etTipe.getText().toString().trim();
            String nominal = etNominal.getText().toString().trim();
            String progress = etProgress.getText().toString().trim();

            if (judul.isEmpty() || nominal.isEmpty() || progress.isEmpty()) {
                Toast.makeText(this, "Judul, nominal, dan tahap progress wajib diisi", Toast.LENGTH_SHORT).show();
                return;
            }

            if (tipe.isEmpty()) {
                tipe = "Karya Seni";
            }

            String entry = "• " + judul + " (" + tipe + ")\n"
                    + "  Nominal: Rp " + nominal + " | Progress: " + progress + "\n\n";
            logBuilder.insert(0, entry);
            tvDaftar.setText(logBuilder.toString().trim());

            etJudul.setText("");
            etTipe.setText("");
            etNominal.setText("");
            etProgress.setText("");
            Toast.makeText(this, "Catatan tersimpan", Toast.LENGTH_SHORT).show();
        });
    }
}