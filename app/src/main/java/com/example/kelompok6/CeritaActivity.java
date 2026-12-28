package com.example.kelompok6;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class CeritaActivity extends AppCompatActivity {

    MaterialCardView cardRumahGadang, cardMalinKundang, cardSitiNurbaya, cardSabai, cardCinduaMato, cardIlmuPengetahuan;
    ImageView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cerita);

        initView();

        btnBack.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            onBackPressed();
        });

        setupClickListeners();
    }

    private void initView() {
        cardRumahGadang = findViewById(R.id.cardRumahGadang);
        cardMalinKundang = findViewById(R.id.cardMalinKundang);
        cardSitiNurbaya = findViewById(R.id.cardSitiNurbaya);
        cardSabai = findViewById(R.id.cardSabai);
        cardCinduaMato = findViewById(R.id.cardCinduaMato);
        cardIlmuPengetahuan = findViewById(R.id.cardIlmuPengetahuan);
        btnBack = findViewById(R.id.btnBack);
    }

    private void setupClickListeners() {
        cardRumahGadang.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            bukaDetailCerita(0);
        });
        cardMalinKundang.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            bukaDetailCerita(1);
        });
        cardSitiNurbaya.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            bukaDetailCerita(2);
        });
        cardSabai.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            bukaDetailCerita(3);
        });
        cardCinduaMato.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            bukaDetailCerita(4);
        });
        cardIlmuPengetahuan.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            bukaDetailCerita(5);
        });
    }

    private void bukaDetailCerita(int index) {
        Intent intent = new Intent(CeritaActivity.this, DetailCeritaActivity.class);
        intent.putExtra("INDEX", index);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, android.R.anim.fade_out);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, R.anim.slide_out_left);
    }
}
