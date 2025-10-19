package com.example.projectapk;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AbjadMenuActivity extends AppCompatActivity {

    private final String[] hurufList = {
            "A", "B", "C", "D", "E", "F", "G",
            "H", "I", "J", "K", "L", "M", "N",
            "O", "P", "Q", "R", "S", "T", "U",
            "V", "W", "X", "Y", "Z"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_abjad_menu);

        // Tombol kembali ke MenuActivity
        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(AbjadMenuActivity.this, MenuActivity.class);
            startActivity(intent);
            finish();
        });

        // Klik huruf A–Z
        for (String huruf : hurufList) {
            int resId = getResources().getIdentifier("txt_" + huruf, "id", getPackageName());
            TextView textView = findViewById(resId);

            if (textView != null) {
                textView.setOnClickListener(v -> {
                    Intent intent = new Intent(AbjadMenuActivity.this, AbjadDetailActivity.class);
                    intent.putExtra("huruf", huruf);
                    startActivity(intent);
                });
            }
        }
    }
}





