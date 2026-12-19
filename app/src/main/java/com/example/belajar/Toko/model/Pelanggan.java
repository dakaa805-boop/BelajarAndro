package com.example.belajar.Toko.model;

import androidx.appcompat.app.AppCompatActivity;

public class Pelanggan extends AppCompatActivity{
    public String id;
    public String nama;
    public int no_HP;
    public String alamat;
    public String status;

    public Pelanggan(String id, String nama, int no_HP, String alamat, String status) {
        this.id = id;
        this.nama = nama;
        this.no_HP = no_HP;
        this.alamat = alamat;
        this.status = status;
    }

    public String getId() {return id;}
    public String getnama() {return nama;}
    public int getNo_HP() {return no_HP;}
    public String getAlamat() {return alamat;}
    public String getStatus() {return status;}

    public String getInisial() {
        if (nama == null || nama.trim().isEmpty()) {
            return "?";
        }
        String[] parts = nama.trim().split("\\s");
        if (parts.length == 1) {
            return parts[0].substring(0,1).toUpperCase();
        }
        return (parts[0].substring(0,1) + parts[1].substring(0,1).toUpperCase());
    }

}
