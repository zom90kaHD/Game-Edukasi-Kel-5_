package com.example.kelompok6;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.card.MaterialCardView;

import java.text.NumberFormat;
import java.util.Locale;

public class HomeActivity extends AppCompatActivity {

    MaterialCardView btnCerita, btnKuis, btnLeaderboard, btnBadge, btnTentang, cvKeluar, cvUserProfile;
    ImageView btnMusicToggle;
    TextView tvHomeUsername, tvHomeScore;
    Button btnLoginProfile;

    private final String[] namaLagu = {
            "Anak Daro", "Malam Bainai", "Tak Tong Tong", "Ayam Den Lapeh",
            "Sepatu Gelang", "Kambanglah Bungo", "Andam Oi Andam", "Din Din Badindin",
            "Ganti Malereang", "Malereng Tabing"
    };
    private final int[] resLagu = {
            R.raw.anak_daro, R.raw.malam_bainai, R.raw.tak_tong_tong, R.raw.ayam_den_lapeh,
            R.raw.sepatu_gelang, R.raw.kambanglah_bungo, R.raw.andam_andam, R.raw.din_din_badindin,
            R.raw.malereang_ai, R.raw.malereng_tabing_malereng_mak_oi
    };

    private PlaylistAdapter activePlaylistAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        MusicManager.startMusic(this);

        btnCerita = findViewById(R.id.btnCerita);
        btnKuis = findViewById(R.id.btnKuis);
        btnLeaderboard = findViewById(R.id.btnLeaderboard);
        btnBadge = findViewById(R.id.btnBadge);
        btnTentang = findViewById(R.id.btnTentang);
        btnMusicToggle = findViewById(R.id.btnMusicToggle);
        cvKeluar = findViewById(R.id.cvKeluar);

        cvUserProfile = findViewById(R.id.cvUserProfile);
        tvHomeUsername = findViewById(R.id.tvHomeUsername);
        tvHomeScore = findViewById(R.id.tvHomeScore);
        btnLoginProfile = findViewById(R.id.btnLoginProfile);

        updateMusicIcon();
        updateUserProfile();

        MusicManager.setMusicChangeListener(resId -> {
            if (activePlaylistAdapter != null) {
                runOnUiThread(() -> {
                    for (int i = 0; i < resLagu.length; i++) {
                        if (resLagu[i] == resId) {
                            activePlaylistAdapter.setCurrentPlayingIndex(i);
                            break;
                        }
                    }
                });
            }
        });

        btnMusicToggle.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            tampilkanDialogPlaylist();
        });

        btnCerita.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            startActivity(new Intent(HomeActivity.this, CeritaActivity.class));
            overridePendingTransition(R.anim.slide_in_right, android.R.anim.fade_out);
        });

        btnKuis.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            if (!UserManager.isLoggedIn(this)) {
                tampilkanDialogWajibLogin();
            } else {
                startActivity(new Intent(HomeActivity.this, KategoriKuisActivity.class));
                overridePendingTransition(R.anim.slide_in_right, android.R.anim.fade_out);
            }
        });

        btnLeaderboard.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            startActivity(new Intent(HomeActivity.this, LeaderboardActivity.class));
            overridePendingTransition(R.anim.slide_in_right, android.R.anim.fade_out);
        });

        btnBadge.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            startActivity(new Intent(HomeActivity.this, BadgeActivity.class));
            overridePendingTransition(R.anim.slide_in_right, android.R.anim.fade_out);
        });

        btnTentang.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            startActivity(new Intent(HomeActivity.this, TentangActivity.class));
            overridePendingTransition(R.anim.slide_in_right, android.R.anim.fade_out);
        });

        View.OnClickListener profileListener = v -> {
            MusicManager.playClickSound(this);
            if (UserManager.isLoggedIn(this)) {
                startActivity(new Intent(HomeActivity.this, ProfileActivity.class));
            } else {
                startActivity(new Intent(HomeActivity.this, LoginActivity.class));
            }
        };
        btnLoginProfile.setOnClickListener(profileListener);
        if (cvUserProfile != null) {
            cvUserProfile.setOnClickListener(profileListener);
        }

        cvKeluar.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            tampilkanDialogKeluar();
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                tampilkanDialogKeluar();
            }
        });
    }

    private void updateUserProfile() {
        String username = UserManager.getCurrentUsername(this);
        int score = UserManager.getCurrentScore(this);
        NumberFormat formatter = NumberFormat.getInstance(new Locale("id", "ID"));

        ImageView ivUserAvatar = findViewById(R.id.ivUserAvatar);
        if (ivUserAvatar != null) {
            int avatarRes = UserManager.getCurrentUserAvatar(this);
            if (avatarRes != 0 && avatarRes != R.drawable.ic_person) {
                ivUserAvatar.setImageResource(avatarRes);
                ivUserAvatar.setImageTintList(null);
                ivUserAvatar.setPadding(0, 0, 0, 0);
            } else {
                ivUserAvatar.setImageResource(R.drawable.ic_person);
                ivUserAvatar.setImageTintList(ColorStateList.valueOf(Color.parseColor("#FFD700")));
            }
        }

        if (tvHomeUsername != null) {
            tvHomeUsername.setText("Halo, " + username + "!");
        }
        if (tvHomeScore != null) {
            tvHomeScore.setText("Total Skor: " + formatter.format(score) + " Poin");
        }
        if (btnLoginProfile != null) {
            btnLoginProfile.setText(UserManager.isLoggedIn(this) ? "Profil" : "Login");
        }
    }

    private void tampilkanDialogWajibLogin() {
        new AlertDialog.Builder(this)
                .setTitle("Akses Kuis Terbatas")
                .setMessage("Anda harus membuat akun atau login terlebih dahulu untuk menjawab Kuis Budaya!")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("Login / Daftar", (dialog, which) -> {
                    MusicManager.playClickSound(this);
                    startActivity(new Intent(HomeActivity.this, LoginActivity.class));
                })
                .setNegativeButton("Batal", (dialog, which) -> MusicManager.playClickSound(this))
                .show();
    }

    private void tampilkanDialogKeluar() {
        new AlertDialog.Builder(this)
                .setTitle("Keluar Aplikasi")
                .setMessage("Apakah Anda yakin ingin keluar dari aplikasi RANCAK?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("Ya", (dialog, which) -> {
                    MusicManager.playClickSound(this);
                    MusicManager.stopMusic();
                    finishAffinity();
                })
                .setNegativeButton("Tidak", (dialog, which) -> MusicManager.playClickSound(this))
                .show();
    }

    private void tampilkanDialogPlaylist() {
        BottomSheetDialog dialog = new BottomSheetDialog(this, R.style.BottomSheetDialogTheme);
        View view = getLayoutInflater().inflate(R.layout.dialog_playlist, null);
        dialog.setContentView(view);

        RecyclerView rvPlaylist = view.findViewById(R.id.rvPlaylist);
        Button btnMuteToggle = view.findViewById(R.id.btnMuteToggle);
        ImageButton btnShuffle = view.findViewById(R.id.btnShuffle);
        SeekBar sbVolume = view.findViewById(R.id.sbVolume);
        TextView tvVolumePercent = view.findViewById(R.id.tvVolumePercent);

        activePlaylistAdapter = new PlaylistAdapter(namaLagu, position -> {
            MusicManager.playClickSound(this);
            MusicManager.playSong(this, resLagu[position]);
            updateMusicIcon();
            Toast.makeText(this, "Memutar: " + namaLagu[position], Toast.LENGTH_SHORT).show();
        });

        int currentResId = MusicManager.getCurrentResId();
        for (int i = 0; i < resLagu.length; i++) {
            if (resLagu[i] == currentResId) {
                activePlaylistAdapter.setCurrentPlayingIndex(i);
                break;
            }
        }

        rvPlaylist.setLayoutManager(new LinearLayoutManager(this));
        rvPlaylist.setAdapter(activePlaylistAdapter);

        dialog.setOnDismissListener(d -> activePlaylistAdapter = null);

        int currentVol = (int) (MusicManager.getVolume() * 100);
        sbVolume.setProgress(currentVol);
        if (tvVolumePercent != null) {
            tvVolumePercent.setText(currentVol + "%");
        }

        sbVolume.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    MusicManager.setVolume(progress / 100f);
                    if (tvVolumePercent != null) {
                        tvVolumePercent.setText(progress + "%");
                    }
                }
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        btnMuteToggle.setText(MusicManager.isMuted() ? "Hidupkan Musik" : "Matikan Musik");
        btnMuteToggle.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            MusicManager.toggleMusic(this);
            updateMusicIcon();
            dialog.dismiss();
        });

        btnShuffle.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            MusicManager.playRandomSong(this);
            updateMusicIcon();
            Toast.makeText(this, "Memutar secara acak", Toast.LENGTH_SHORT).show();
        });

        dialog.show();
    }

    private void updateMusicIcon() {
        if (MusicManager.isMuted()) {
            btnMusicToggle.setImageResource(android.R.drawable.ic_lock_silent_mode);
        } else {
            btnMusicToggle.setImageResource(android.R.drawable.ic_lock_silent_mode_off);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        MusicManager.startMusic(this);
        updateMusicIcon();
        updateUserProfile();
    }
}
