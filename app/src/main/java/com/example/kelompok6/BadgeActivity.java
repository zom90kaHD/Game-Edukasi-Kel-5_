package com.example.kelompok6;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BadgeActivity extends AppCompatActivity {

    ImageView imgBadge1;
    ImageView imgBadge2;
    ImageView imgBadge3;
    ImageView btnBack;

    TextView tvStatus1;
    TextView tvStatus2;
    TextView tvStatus3;

    TextView tvProgressBadge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_badge);

        imgBadge1 = findViewById(R.id.imgBadge1);
        imgBadge2 = findViewById(R.id.imgBadge2);
        imgBadge3 = findViewById(R.id.imgBadge3);
        btnBack = findViewById(R.id.btnBack);

        tvStatus1 = findViewById(R.id.tvStatus1);
        tvStatus2 = findViewById(R.id.tvStatus2);
        tvStatus3 = findViewById(R.id.tvStatus3);

        tvProgressBadge = findViewById(R.id.tvProgressBadge);

        btnBack.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            finish();
        });

        tampilBadge();
    }

    private void tampilBadge() {
        int totalTerbuka = 0;

        if (BadgeManager.isPenjelajahUnlocked(this)) {
            imgBadge1.setImageResource(R.drawable.badge_penjelajah);
            imgBadge1.setAlpha(1.0f);
            tvStatus1.setText("Terbuka");
            tvStatus1.setTextColor(getResources().getColor(R.color.correct_green));
            totalTerbuka++;
        } else {
            imgBadge1.setImageResource(R.drawable.lock);
            imgBadge1.setAlpha(0.5f);
            tvStatus1.setText("Terkunci");
        }

        if (BadgeManager.isAhliUnlocked(this)) {
            imgBadge2.setImageResource(R.drawable.badge_ahli);
            imgBadge2.setAlpha(1.0f);
            tvStatus2.setText("Terbuka");
            tvStatus2.setTextColor(getResources().getColor(R.color.correct_green));
            totalTerbuka++;
        } else {
            imgBadge2.setImageResource(R.drawable.lock);
            imgBadge2.setAlpha(0.5f);
            tvStatus2.setText("Terkunci");
        }

        if (BadgeManager.isMasterUnlocked(this)) {
            imgBadge3.setImageResource(R.drawable.badge_master);
            imgBadge3.setAlpha(1.0f);
            tvStatus3.setText("Gelar Tertinggi!");
            tvStatus3.setTextColor(getResources().getColor(R.color.gold));
            totalTerbuka++;
        } else {
            imgBadge3.setImageResource(R.drawable.lock);
            imgBadge3.setAlpha(0.5f);
        }

        tvProgressBadge.setText(totalTerbuka + " / 3 Lencana Terkumpul");
    }
}
