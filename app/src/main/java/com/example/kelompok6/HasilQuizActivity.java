package com.example.kelompok6;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class HasilQuizActivity extends AppCompatActivity {

    TextView tvSkor, tvTotalSkorInfo;
    Button btnMainLagi, btnKembaliMenu, btnPembahasan, btnLeaderboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil_quiz);

        MusicManager.pauseMusic();
        playFinishSound();

        tvSkor = findViewById(R.id.tvSkor);
        tvTotalSkorInfo = findViewById(R.id.tvTotalSkorInfo);
        btnMainLagi = findViewById(R.id.btnMainLagi);
        btnKembaliMenu = findViewById(R.id.btnKembaliMenu);
        btnPembahasan = findViewById(R.id.btnPembahasan);
        btnLeaderboard = findViewById(R.id.btnLeaderboard);

        int skor = getIntent().getIntExtra("SKOR", 0);
        tvSkor.setText(String.valueOf(skor));

        // Tambahkan & simpan skor ke database & leaderboard secara otomatis
        UserManager.addScore(this, skor);

        if (tvTotalSkorInfo != null) {
            tvTotalSkorInfo.setText("Pemain: " + UserManager.getCurrentUsername(this) + " | Total Skor: " + UserManager.getCurrentScore(this));
        }

        checkBadges(skor);

        btnPembahasan.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            Intent intent = new Intent(HasilQuizActivity.this, PembahasanActivity.class);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        if (btnLeaderboard != null) {
            btnLeaderboard.setOnClickListener(v -> {
                MusicManager.playClickSound(this);
                Intent intent = new Intent(HasilQuizActivity.this, LeaderboardActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            });
        }

        btnMainLagi.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            startActivity(new Intent(HasilQuizActivity.this, KategoriKuisActivity.class));
            finish();
        });

        btnKembaliMenu.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            startActivity(new Intent(HasilQuizActivity.this, HomeActivity.class));
            finish();
        });
    }

    private void playFinishSound() {
        MediaPlayer mp = MediaPlayer.create(this, R.raw.finish);
        if (mp != null) {
            mp.start();
            mp.setOnCompletionListener(MediaPlayer::release);
        }
    }

    private void checkBadges(int skor) {
        if (skor >= 50 && !BadgeManager.isPenjelajahUnlocked(this)) {
            BadgeManager.unlockPenjelajah(this);
            tampilBadgeBaru("🏆 Badge Penjelajah Terbuka!");
        }
        if (skor >= 80 && !BadgeManager.isAhliUnlocked(this)) {
            BadgeManager.unlockAhli(this);
            tampilBadgeBaru("🏆 Badge Ahli Budaya Terbuka!");
        }
        if (BadgeManager.isPenjelajahUnlocked(this) && BadgeManager.isAhliUnlocked(this) && !BadgeManager.isMasterUnlocked(this)) {
            BadgeManager.unlockMaster(this);
            tampilBadgeBaru("👑 Badge Master Rancak Terbuka!");
        }
    }

    private void tampilBadgeBaru(String pesan) {
        Snackbar.make(findViewById(android.R.id.content), pesan, Snackbar.LENGTH_LONG).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }
}
