package com.example.kelompok6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class LeaderboardActivity extends AppCompatActivity implements LeaderboardManager.OnLeaderboardChangeListener {

    private RecyclerView rvLeaderboard;
    private LeaderboardAdapter adapter;
    private TextView tvCurrentUser, tvCurrentScore, tvTotalUsers, tvLiveStatus;
    private Button btnAccount;
    private MaterialCardView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        MusicManager.startMusic(this);

        btnBack = findViewById(R.id.btnBack);
        rvLeaderboard = findViewById(R.id.rvLeaderboard);
        tvCurrentUser = findViewById(R.id.tvCurrentUser);
        tvCurrentScore = findViewById(R.id.tvCurrentScore);
        tvTotalUsers = findViewById(R.id.tvTotalUsers);
        tvLiveStatus = findViewById(R.id.tvLiveStatus);
        btnAccount = findViewById(R.id.btnAccount);

        adapter = new LeaderboardAdapter();
        rvLeaderboard.setLayoutManager(new LinearLayoutManager(this));
        rvLeaderboard.setAdapter(adapter);

        if (tvLiveStatus != null) {
            AlphaAnimation anim = new AlphaAnimation(1.0f, 0.3f);
            anim.setDuration(800);
            anim.setRepeatMode(Animation.REVERSE);
            anim.setRepeatCount(Animation.INFINITE);
            tvLiveStatus.startAnimation(anim);
        }

        btnBack.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            finish();
        });

        btnAccount.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            startActivity(new Intent(LeaderboardActivity.this, LoginActivity.class));
        });
    }

    private void updateFooterUserInfo() {
        String currentName = UserManager.getCurrentUsername(this);
        int score = UserManager.getCurrentScore(this);
        int totalUsers = UserManager.getTotalUsersCount(this);
        NumberFormat formatter = NumberFormat.getInstance(new Locale("id", "ID"));

        tvCurrentUser.setText("Pemain: " + currentName);
        tvCurrentScore.setText("Skor Anda: " + formatter.format(score));

        if (tvTotalUsers != null) {
            tvTotalUsers.setText("Total Pemain di Leaderboard: " + totalUsers + " Orang");
        }

        if (UserManager.isLoggedIn(this)) {
            btnAccount.setText("Ganti Akun");
        } else {
            btnAccount.setText("Login");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        MusicManager.startMusic(this);
        LeaderboardManager.getInstance().addListener(this);
        LeaderboardManager.getInstance().startRealtimeUpdates(this);
        updateFooterUserInfo();

        List<LeaderboardItem> items = LeaderboardManager.getInstance().getLeaderboardList(this);
        adapter.setItems(items);
    }

    @Override
    protected void onPause() {
        super.onPause();
        LeaderboardManager.getInstance().stopRealtimeUpdates();
        LeaderboardManager.getInstance().removeListener(this);
    }

    @Override
    public void onLeaderboardChanged(List<LeaderboardItem> items) {
        runOnUiThread(() -> {
            adapter.setItems(items);
            updateFooterUserInfo();
        });
    }
}

