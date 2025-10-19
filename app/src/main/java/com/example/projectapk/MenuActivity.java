package com.example.projectapk;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        // 🔙 Tombol panah kembali ke halaman utama
        ImageButton btnBack = findViewById(R.id.btnBack);
        Animation bounceAnim = AnimationUtils.loadAnimation(this, R.anim.arrow_bounce);
        btnBack.startAnimation(bounceAnim);
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // 🔠 Tombol ABJAD
        Button btnPilihAbjad = findViewById(R.id.btn_pilih_abjad);
        btnPilihAbjad.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, AbjadMenuActivity.class);
            startActivity(intent);
        });

        // 123 Tombol ANGKA
        Button btnPilihAngka = findViewById(R.id.btn_pilih_angka);
        btnPilihAngka.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, AngkaMenuActivity.class);
            startActivity(intent);
        });

        // Tombol Hewan
        Button btnHewan = findViewById(R.id.btn_pilih_hewan);
        btnHewan.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, HewanActivity.class);
            startActivity(intent);
        });



        // 🍎 Tombol BUAH
        Button btnBuah = findViewById(R.id.btn_pilih_buah);
        btnBuah.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, BuahActivity.class);
            startActivity(intent);
        });
    }
}







