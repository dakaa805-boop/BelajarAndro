package com.example.belajar;


public class Mahasiswa {
    private String Name;

    private String Nim;

    private String Jurusan;
    private String Umur;

    public Mahasiswa(String name, String nim, String jurusan, String Umur) {
        this.Name = name;
        this.Nim = nim;
        this.Jurusan = jurusan;
        this.Umur  = Umur;
    }

    public String getName() {
        return Name;
    }

    public String getNim() {
        return Nim;
    }

    public String getJurusan() {
        return Jurusan;
    }
    public String getUmur(){return Umur;}
}

