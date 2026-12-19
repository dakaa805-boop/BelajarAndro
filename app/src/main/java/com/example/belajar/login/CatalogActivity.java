package com.example.belajar;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CatalogActivity extends AppCompatActivity {

    private final StringBuilder katalogBuilder = new StringBuilder();
    private String karyaTerakhir = "-";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalog);

        EditText etJudul = findViewById(R.id.etJudulArt);
        EditText etJenis = findViewById(R.id.etJenisArt);
        EditText etUkuran = findViewById(R.id.etUkuranArt);
        EditText etHarga = findViewById(R.id.etHargaArt);
        EditText etTemaKategori = findViewById(R.id.etTemaKategori);
        Button btnSimpan = findViewById(R.id.btnTambahKatalog);
        Button btnPilih = findViewById(R.id.btnPilihKarya);
        TextView tvPilihan = findViewById(R.id.tvStatusPilihan);
        TextView tvList = findViewById(R.id.tvListKatalog);

        btnSimpan.setOnClickListener(v -> {
            String judul = etJudul.getText().toString().trim();
            String jenis = etJenis.getText().toString().trim();
            String ukuran = etUkuran.getText().toString().trim();
            String harga = etHarga.getText().toString().trim();
            String temaKategori = etTemaKategori.getText().toString().trim();

            if (judul.isEmpty() || jenis.isEmpty() || harga.isEmpty()) {
                Toast.makeText(this, "Judul, tipe (Digital/Asli), dan harga wajib diisi", Toast.LENGTH_SHORT).show();
                return;
            }

            if (ukuran.isEmpty()) ukuran = "Standar";
            if (temaKategori.isEmpty()) temaKategori = "Umum";

            karyaTerakhir = judul + " (" + jenis + " - Rp " + harga + ")";

            String item = "• " + judul + " [" + jenis + "]\n"
                    + "  Ukuran: " + ukuran + " | Harga: Rp " + harga + "\n"
                    + "  Tema & Category: " + temaKategori + "\n\n";

            katalogBuilder.insert(0, item);
            tvList.setText(katalogBuilder.toString().trim());

            etJudul.setText("");
            etJenis.setText("");
            etUkuran.setText("");
            etHarga.setText("");
            etTemaKategori.setText("");
            Toast.makeText(this, "Data art ditambahkan", Toast.LENGTH_SHORT).show();
        });

        btnPilih.setOnClickListener(v -> {
            tvPilihan.setText("Karya terpilih: " + karyaTerakhir);
            Toast.makeText(this, "Dipilih: " + karyaTerakhir, Toast.LENGTH_SHORT).show();
        });
    }
}