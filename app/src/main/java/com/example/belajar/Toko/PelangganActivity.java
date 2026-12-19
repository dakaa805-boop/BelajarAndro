package com.example.belajar.Toko;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.belajar.R;
import com.example.belajar.Toko.adapter.PelangganAdapter;
import com.example.belajar.Toko.model.Pelanggan;

import java.util.ArrayList;

public class PelangganActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pelanggan);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Data pelanggan");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }


        ListView listView = findViewById(R.id.ListPelanggan);
        ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();
        daftarPelanggan.add(new Pelanggan("USR-01", "Joko", 0, "BanyuUrip", "Aktif"));
        daftarPelanggan.add(new Pelanggan("USR-02", "Narni", 3, "AirAn", "Aktif"));
        daftarPelanggan.add(new Pelanggan("USR-03", "Doom", 7, "Banyukas", "Aktif"));
        daftarPelanggan.add(new Pelanggan("USR-04", "Steve", 8, "BanyuWagi", "Aktif"));

        PelangganAdapter adapter = new PelangganAdapter(this, daftarPelanggan);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Pelanggan dipilih= daftarPelanggan.get(position);
                Toast.makeText(PelangganActivity.this, dipilih.getnama() + "(" + dipilih .getNo_HP() + ")", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
