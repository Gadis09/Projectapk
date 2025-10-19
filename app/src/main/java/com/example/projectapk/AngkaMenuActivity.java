package com.example.projectapk;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AngkaMenuActivity extends AppCompatActivity {

    private RecyclerView recyclerAngka;
    private List<String> angkaList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_angka_menu);

        recyclerAngka = findViewById(R.id.recyclerAngka);
        ImageButton btnBack = findViewById(R.id.btnBack);

        // isi angka 1–100 otomatis
        for (int i = 1; i <= 100; i++) {
            angkaList.add(String.valueOf(i));
        }

        // tampilkan dalam grid 5 kolom
        recyclerAngka.setLayoutManager(new GridLayoutManager(this, 5));
        AngkaAdapter adapter = new AngkaAdapter(angkaList, angka -> {
            Intent intent = new Intent(AngkaMenuActivity.this, AngkaDetailActivity.class);
            intent.putExtra("angka", angka);
            startActivity(intent);
        });
        recyclerAngka.setAdapter(adapter);

        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(AngkaMenuActivity.this, MenuActivity.class);
            startActivity(intent);
            finish();
        });
    }
}

