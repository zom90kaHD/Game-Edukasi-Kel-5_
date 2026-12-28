package com.example.kelompok6;

public class Badge {

    private String namaBadge;
    private String deskripsi;
    private int gambar;

    public Badge(String namaBadge,
                 String deskripsi,
                 int gambar) {

        this.namaBadge = namaBadge;
        this.deskripsi = deskripsi;
        this.gambar = gambar;
    }

    public String getNamaBadge() {
        return namaBadge;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public int getGambar() {
        return gambar;
    }
}