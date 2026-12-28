package com.example.kelompok6;

import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class QuizActivity extends AppCompatActivity {

    TextView tvNomor, tvPertanyaan, tvTimer;
    ImageView imgSoal;
    ImageButton btnPlaylist;
    ProgressBar progressBar;
    Button btnJawab, btnPlayAudio;
    RadioButton rbA, rbB, rbC, rbD;
    MaterialCardView cardA, cardB, cardC, cardD, cardSoal;
    ArrayList<Soal> daftarSoal;
    
    public static ArrayList<Soal> listPembahasan;

    int index = 0;
    int skor = 0;
    CountDownTimer countDownTimer;
    long waktuSisaMillis;
    int waktuDefault = 60;
    MediaPlayer mediaPlayer;

    Animation animCorrect, animWrong;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!UserManager.isLoggedIn(this)) {
            Toast.makeText(this, "Anda harus login terlebih dahulu untuk menjawab kuis!", Toast.LENGTH_LONG).show();
            startActivity(new Intent(QuizActivity.this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_quiz);

        MusicManager.pauseMusic();

        initView();
        loadSoal();


        if (daftarSoal != null && !daftarSoal.isEmpty()) {
            Collections.shuffle(daftarSoal);
            if (daftarSoal.size() > 10) {
                daftarSoal = new ArrayList<>(daftarSoal.subList(0, 10));
            }
            listPembahasan = daftarSoal;
            tampilSoal();
        } else {
            Toast.makeText(this, "Soal belum tersedia untuk kategori ini!", Toast.LENGTH_SHORT).show();
            finish();
        }

        btnJawab.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            cekJawaban();
        });
        
        btnPlayAudio.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            putarAudio();
        });
        
        if (btnPlaylist != null) {
            btnPlaylist.setVisibility(View.GONE);
        }

        setupSingleSelection();
    }

    private void initView() {
        tvNomor = findViewById(R.id.tvNomor);
        tvPertanyaan = findViewById(R.id.tvPertanyaan);
        tvTimer = findViewById(R.id.tvTimer);
        imgSoal = findViewById(R.id.imgSoal);
        btnPlaylist = findViewById(R.id.btnPlaylist);
        progressBar = findViewById(R.id.progressBar);
        btnJawab = findViewById(R.id.btnJawab);
        btnPlayAudio = findViewById(R.id.btnPlayAudio);
        rbA = findViewById(R.id.rbA);
        rbB = findViewById(R.id.rbB);
        rbC = findViewById(R.id.rbC);
        rbD = findViewById(R.id.rbD);
        
        cardA = findViewById(R.id.cardA);
        cardB = findViewById(R.id.cardB);
        cardC = findViewById(R.id.cardC);
        cardD = findViewById(R.id.cardD);
        cardSoal = findViewById(R.id.cardSoal);

        animCorrect = AnimationUtils.loadAnimation(this, R.anim.bounce);
        animWrong = AnimationUtils.loadAnimation(this, R.anim.shake);
    }

    private void setupSingleSelection() {
        View.OnClickListener listener = v -> {
            MusicManager.playClickSound(this);
            rbA.setChecked(v.getId() == R.id.rbA);
            rbB.setChecked(v.getId() == R.id.rbB);
            rbC.setChecked(v.getId() == R.id.rbC);
            rbD.setChecked(v.getId() == R.id.rbD);
            
            resetCardColors();
        };
        rbA.setOnClickListener(listener);
        rbB.setOnClickListener(listener);
        rbC.setOnClickListener(listener);
        rbD.setOnClickListener(listener);

        cardA.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            rbA.setChecked(true);
            rbB.setChecked(false);
            rbC.setChecked(false);
            rbD.setChecked(false);
            resetCardColors();
        });
        cardB.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            rbA.setChecked(false);
            rbB.setChecked(true);
            rbC.setChecked(false);
            rbD.setChecked(false);
            resetCardColors();
        });
        cardC.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            rbA.setChecked(false);
            rbB.setChecked(false);
            rbC.setChecked(true);
            rbD.setChecked(false);
            resetCardColors();
        });
        cardD.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            rbA.setChecked(false);
            rbB.setChecked(false);
            rbC.setChecked(false);
            rbD.setChecked(true);
            resetCardColors();
        });
    }

    private void resetCardColors() {
        cardA.setStrokeColor(Color.TRANSPARENT);
        cardB.setStrokeColor(Color.TRANSPARENT);
        cardC.setStrokeColor(Color.TRANSPARENT);
        cardD.setStrokeColor(Color.TRANSPARENT);
    }

    private void loadSoal() {
        String type = getIntent().getStringExtra("TYPE");
        String level = getIntent().getStringExtra("LEVEL");
        if (type == null) type = "biasa";
        if (level == null) level = "mudah";

        try {
            daftarSoal = DatabaseHelper.getInstance(this).getSoalByTypeAndLevel(type, level);
        } catch (Exception e) {
            e.printStackTrace();
            daftarSoal = null;
        }

        if (daftarSoal == null || daftarSoal.isEmpty()) {
            ArrayList<Soal> filtered = new ArrayList<>();
            for (Soal s : DataSoal.getAllSoal()) {
                if (type.equalsIgnoreCase(s.getType()) && level.equalsIgnoreCase(s.getLevel())) {
                    filtered.add(s);
                }
            }
            daftarSoal = filtered;
        }
    }

    private void playSfx(int resId) {
        MediaPlayer mp = MediaPlayer.create(this, resId);
        if (mp != null) {
            mp.start();
            mp.setOnCompletionListener(MediaPlayer::release);
        }
    }

    private void tampilSoal() {
        resetCardColors();
        Soal soal = daftarSoal.get(index);
        tvNomor.setText(String.format(Locale.getDefault(), "Soal %d/%d", index + 1, daftarSoal.size()));
        progressBar.setMax(daftarSoal.size());
        progressBar.setProgress(index + 1);
        tvPertanyaan.setText(soal.getPertanyaan());
        rbA.setText(String.format(Locale.getDefault(), "A. %s", soal.getOpsiA()));
        rbB.setText(String.format(Locale.getDefault(), "B. %s", soal.getOpsiB()));
        rbC.setText(String.format(Locale.getDefault(), "C. %s", soal.getOpsiC()));
        rbD.setText(String.format(Locale.getDefault(), "D. %s", soal.getOpsiD()));

        rbA.setChecked(false);
        rbB.setChecked(false);
        rbC.setChecked(false);
        rbD.setChecked(false);

        if (soal.getGambar() != 0) {
            imgSoal.setVisibility(View.VISIBLE);
            imgSoal.setImageResource(soal.getGambar());
        } else {
            imgSoal.setVisibility(View.GONE);
        }

        long durasiDetik = waktuDefault;
        if (soal.getAudio() != 0) {
            btnPlayAudio.setVisibility(View.VISIBLE);
            MediaPlayer tempPlayer = MediaPlayer.create(this, soal.getAudio());
            if (tempPlayer != null) {
                durasiDetik = (tempPlayer.getDuration() / 1000) + 60;
                tempPlayer.release();
            }
        } else {
            btnPlayAudio.setVisibility(View.GONE);
        }
        mulaiTimer(durasiDetik * 1000L);
    }

    private void mulaiTimer(long durasiMillis) {
        if (countDownTimer != null) countDownTimer.cancel();
        waktuSisaMillis = durasiMillis;
        countDownTimer = new CountDownTimer(durasiMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                waktuSisaMillis = millisUntilFinished;
                tvTimer.setText(String.format(Locale.getDefault(), "⏱ %d", millisUntilFinished / 1000));
            }
            @Override
            public void onFinish() {
                waktuSisaMillis = 0;
                lanjutKeSoalBerikutnya();
            }
        };
        countDownTimer.start();
    }

    private void cekJawaban() {
        String jawabanDipilih = "";
        MaterialCardView cardTerpilih = null;

        if (rbA.isChecked()) { jawabanDipilih = "A"; cardTerpilih = cardA; }
        else if (rbB.isChecked()) { jawabanDipilih = "B"; cardTerpilih = cardB; }
        else if (rbC.isChecked()) { jawabanDipilih = "C"; cardTerpilih = cardC; }
        else if (rbD.isChecked()) { jawabanDipilih = "D"; cardTerpilih = cardD; }
        
        if (jawabanDipilih.isEmpty()) {
            Toast.makeText(this, "Pilih jawaban terlebih dahulu!", Toast.LENGTH_SHORT).show();
            return;
        }

        Soal soal = daftarSoal.get(index);
        if (jawabanDipilih.equals(soal.getJawaban())) {
            skor += 10;
            playSfx(R.raw.correct);
            if (cardTerpilih != null) {
                cardTerpilih.setStrokeColor(Color.GREEN);
                cardTerpilih.startAnimation(animCorrect);
            }
        } else {
            playSfx(R.raw.wrong);
            if (cardTerpilih != null) {
                cardTerpilih.setStrokeColor(Color.RED);
                cardTerpilih.startAnimation(animWrong);
            }
            cardSoal.startAnimation(animWrong);
        }

        btnJawab.setEnabled(false);
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            btnJawab.setEnabled(true);
            lanjutKeSoalBerikutnya();
        }, 1000);
    }

    private void lanjutKeSoalBerikutnya() {
        if (countDownTimer != null) countDownTimer.cancel();
        waktuSisaMillis = 0;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
        index++;
        if (index < daftarSoal.size()) tampilSoal();
        else selesaiQuiz();
    }

    private void putarAudio() {
        Soal soal = daftarSoal.get(index);
        if (soal.getAudio() != 0) {
            if (mediaPlayer != null) mediaPlayer.release();
            mediaPlayer = MediaPlayer.create(this, soal.getAudio());
            mediaPlayer.start();
        }
    }

    private void selesaiQuiz() {
        playSfx(R.raw.finish);
        Intent intent = new Intent(QuizActivity.this, HasilQuizActivity.class);
        intent.putExtra("SKOR", skor);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mediaPlayer != null && mediaPlayer.isPlaying()) mediaPlayer.pause();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (waktuSisaMillis > 0) {
            mulaiTimer(waktuSisaMillis);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) mediaPlayer.release();
        if (countDownTimer != null) countDownTimer.cancel();
    }
}
