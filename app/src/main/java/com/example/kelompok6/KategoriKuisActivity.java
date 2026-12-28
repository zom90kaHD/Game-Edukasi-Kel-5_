package com.example.kelompok6;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class KategoriKuisActivity extends AppCompatActivity {

    MaterialCardView cardSoalGambar, cardSoalMusik, cardSoalBiasa;
    Button btnKembaliMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kategori_kuis);

        cardSoalGambar = findViewById(R.id.cardSoalGambar);
        cardSoalMusik = findViewById(R.id.cardSoalMusik);
        cardSoalBiasa = findViewById(R.id.cardSoalBiasa);
        btnKembaliMenu = findViewById(R.id.btnKembaliMenu);

        cardSoalGambar.setOnClickListener(v -> openLevelSelection("gambar"));
        cardSoalMusik.setOnClickListener(v -> openLevelSelection("audio"));
        cardSoalBiasa.setOnClickListener(v -> openLevelSelection("biasa"));

        btnKembaliMenu.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            finish();
        });
    }

    private void openLevelSelection(String type) {
        MusicManager.playClickSound(this);
        if (!UserManager.isLoggedIn(this)) {
            tampilkanDialogWajibLogin();
            return;
        }
        Intent intent = new Intent(KategoriKuisActivity.this, PilihLevelActivity.class);
        intent.putExtra("TYPE", type);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    private void tampilkanDialogWajibLogin() {
        new AlertDialog.Builder(this)
                .setTitle("Akses Kuis Terbatas")
                .setMessage("Anda harus membuat akun atau login terlebih dahulu untuk menjawab Kuis Budaya!")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("Login / Daftar", (dialog, which) -> {
                    MusicManager.playClickSound(this);
                    startActivity(new Intent(KategoriKuisActivity.this, LoginActivity.class));
                })
                .setNegativeButton("Batal", (dialog, which) -> MusicManager.playClickSound(this))
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        MusicManager.startMusic(this);
    }
}
