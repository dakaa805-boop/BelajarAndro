package com.example.belajar.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.belajar.DashboardActivity;
import com.example.belajar.Mahasiswa;
import com.example.belajar.R;

import com.example.belajar.Widget.WidgetActivity;
import com.example.belajar.login.Login;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home);

        Mahasiswa mahasiswa = new Mahasiswa( "Thomas", "234728382", "Teknologi Informatika", "23");

        TextView txtname = findViewById(R.id.txtname);
        TextView txtnim = findViewById(R.id.txtnim);
        TextView txtjurusan = findViewById(R.id.txtjurusan);
        TextView txtumur = findViewById(R.id.txtumur);

        txtname.setText("Nama: " + mahasiswa.getName());
        txtnim.setText("Nim: "+ mahasiswa.getNim());
        txtjurusan.setText("Jurusan: "+ mahasiswa.getJurusan());
        txtumur.setText("Umur: "+ mahasiswa.getUmur());

        findViewById(R.id.btnbutton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeActivity.this, WidgetActivity.class));
            }
        });

        findViewById(R.id.btnbutton1).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeActivity.this, DashboardActivity.class));
            }
        });
    }





}
