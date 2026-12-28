package com.example.kelompok6;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class PilihLevelActivity extends AppCompatActivity {

    MaterialCardView cardLevelMudah, cardLevelSedang, cardLevelSulit;
    Button btnKembaliKategori;
    String selectedType = "biasa";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pilih_level);

        selectedType = getIntent().getStringExtra("TYPE");
        if (selectedType == null) selectedType = "biasa";

        cardLevelMudah = findViewById(R.id.cardLevelMudah);
        cardLevelSedang = findViewById(R.id.cardLevelSedang);
        cardLevelSulit = findViewById(R.id.cardLevelSulit);
        btnKembaliKategori = findViewById(R.id.btnKembaliKategori);

        cardLevelMudah.setOnClickListener(v -> startQuiz("mudah"));
        cardLevelSedang.setOnClickListener(v -> startQuiz("sedang"));
        cardLevelSulit.setOnClickListener(v -> startQuiz("sulit"));

        btnKembaliKategori.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            finish();
        });
    }

    private void startQuiz(String level) {
        MusicManager.playClickSound(this);
        if (!UserManager.isLoggedIn(this)) {
            tampilkanDialogWajibLogin();
            return;
        }
        Intent intent = new Intent(PilihLevelActivity.this, QuizActivity.class);
        intent.putExtra("TYPE", selectedType);
        intent.putExtra("LEVEL", level);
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
                    startActivity(new Intent(PilihLevelActivity.this, LoginActivity.class));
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
