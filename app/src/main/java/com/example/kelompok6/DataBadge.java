package com.example.kelompok6;

import java.util.ArrayList;

public class DataBadge {

    public static ArrayList<Badge> getBadge(){

        ArrayList<Badge> list = new ArrayList<>();

        list.add(new Badge(
                "Penjelajah Budaya",
                "Skor minimal 50",
                R.drawable.badge_penjelajah
        ));

        list.add(new Badge(
                "Ahli Budaya Minang",
                "Skor minimal 80",
                R.drawable.badge_ahli
        ));

        list.add(new Badge(
                "Master Rancak",
                "Menyelesaikan semua kategori",
                R.drawable.badge_master
        ));

        return list;
    }
}