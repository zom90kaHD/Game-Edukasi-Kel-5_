package com.example.kelompok6;

import java.util.Arrays;
import java.util.List;

public class Cerita {

    private String judul;
    private String isi;
    private int gambar;
    private List<String> halaman;

    public Cerita(String judul,
                  String isi,
                  int gambar) {

        this.judul = judul;
        this.isi = isi;
        this.gambar = gambar;
        this.halaman = Arrays.asList(isi.split("\n\n"));
    }

    public String getJudul() {
        return judul;
    }

    public String getIsi() {
        return isi;
    }

    public int getGambar() {
        return gambar;
    }

    public List<String> getHalaman() {
        return halaman;
    }
}
