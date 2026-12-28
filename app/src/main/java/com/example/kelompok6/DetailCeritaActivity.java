package com.example.kelompok6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;

public class DetailCeritaActivity extends AppCompatActivity {

    ImageView imgCerita;
    TextView tvJudul, tvHalaman;
    ViewPager2 viewPagerCerita;
    Button btnMulaiKuis, btnPrev, btnNext;
    ImageButton btnBackDetail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_cerita);
        
        imgCerita = findViewById(R.id.imgCerita);
        tvJudul = findViewById(R.id.tvJudul);
        tvHalaman = findViewById(R.id.tvHalaman);
        viewPagerCerita = findViewById(R.id.viewPagerCerita);
        btnMulaiKuis = findViewById(R.id.btnMulaiKuis);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);
        btnBackDetail = findViewById(R.id.btnBackDetail);
        
        int index = getIntent().getIntExtra("INDEX", 0);
        ArrayList<Cerita> ceritaList = DataCerita.getCerita();
        Cerita data = ceritaList.get(index);

        tvJudul.setText(data.getJudul());
        imgCerita.setImageResource(data.getGambar());

        CeritaAdapter adapter = new CeritaAdapter(data.getHalaman());
        viewPagerCerita.setAdapter(adapter);

        viewPagerCerita.setPageTransformer((page, position) -> {
            page.setAlpha(0.5f + (1 - Math.abs(position)) * 0.5f);
            page.setScaleY(0.85f + (1 - Math.abs(position)) * 0.15f);
        });

        viewPagerCerita.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                int totalHalaman = data.getHalaman().size();
                tvHalaman.setText("Halaman " + (position + 1) + " dari " + totalHalaman);

                btnPrev.setVisibility(position == 0 ? View.INVISIBLE : View.VISIBLE);
                btnNext.setVisibility(position == totalHalaman - 1 ? View.INVISIBLE : View.VISIBLE);

                if (position == totalHalaman - 1) {
                    btnMulaiKuis.setVisibility(View.VISIBLE);
                } else {
                    btnMulaiKuis.setVisibility(View.GONE);
                }
            }
        });

        btnPrev.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            viewPagerCerita.setCurrentItem(viewPagerCerita.getCurrentItem() - 1);
        });
        btnNext.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            viewPagerCerita.setCurrentItem(viewPagerCerita.getCurrentItem() + 1);
        });

        btnBackDetail.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            onBackPressed();
        });

        btnMulaiKuis.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            Intent intent = new Intent(DetailCeritaActivity.this, KategoriKuisActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.slide_out_right);
    }
}
