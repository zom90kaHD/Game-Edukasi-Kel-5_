package com.example.kelompok6;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class PembahasanActivity extends AppCompatActivity {

    RecyclerView rvPembahasan;
    ImageView btnBack;
    PembahasanAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pembahasan);

        MusicManager.pauseMusic();

        rvPembahasan = findViewById(R.id.rvPembahasan);
        btnBack = findViewById(R.id.btnBack);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                MusicManager.playClickSound(this);
                onBackPressed();
            });
        }

        ArrayList<Soal> dataPembahasan = QuizActivity.listPembahasan;

        if (dataPembahasan != null && rvPembahasan != null) {
            adapter = new PembahasanAdapter(dataPembahasan);
            rvPembahasan.setLayoutManager(new LinearLayoutManager(this));
            rvPembahasan.setAdapter(adapter);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
    }
    
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, R.anim.slide_out_left);
    }
}
