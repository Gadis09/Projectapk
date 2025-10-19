package com.example.projectapk;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class AbjadDetailActivity extends AppCompatActivity {

    private TextToSpeech tts;
    private TextView txtHuruf;
    private ImageView imgHuruf;
    private ImageButton btnNext, btnPrev;
    private int currentIndex = 0;

    // Daftar huruf A–Z
    private final String[] hurufList = {
            "A", "B", "C", "D", "E", "F", "G",
            "H", "I", "J", "K", "L", "M", "N",
            "O", "P", "Q", "R", "S", "T", "U",
            "V", "W", "X", "Y", "Z"
    };

    // Gambar untuk setiap huruf (buat gambar huruf di drawable: a.png, b.png, dst)
    private final int[] gambarHuruf = {
            R.drawable.a, R.drawable.b, R.drawable.c, R.drawable.d, R.drawable.e, R.drawable.f,
            R.drawable.g, R.drawable.h, R.drawable.i, R.drawable.j, R.drawable.k, R.drawable.l,
            R.drawable.m, R.drawable.n, R.drawable.o, R.drawable.p, R.drawable.q, R.drawable.r,
            R.drawable.s, R.drawable.t, R.drawable.u, R.drawable.v, R.drawable.w, R.drawable.x,
            R.drawable.y, R.drawable.z
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_abjad_detail);

        txtHuruf = findViewById(R.id.txtHuruf);
        imgHuruf = findViewById(R.id.imgHuruf);
        btnNext = findViewById(R.id.btnNext);
        btnPrev = findViewById(R.id.btnPrev);

        // Ambil huruf yang dikirim dari AbjadActivity
        String hurufDipilih = getIntent().getStringExtra("huruf");
        if (hurufDipilih != null) {
            for (int i = 0; i < hurufList.length; i++) {
                if (hurufList[i].equalsIgnoreCase(hurufDipilih)) {
                    currentIndex = i;
                    break;
                }
            }
        }

        tampilkanHuruf();

        // Tombol next dan previous
        btnNext.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % hurufList.length;
            tampilkanHuruf();
        });

        btnPrev.setOnClickListener(v -> {
            currentIndex = (currentIndex - 1 + hurufList.length) % hurufList.length;
            tampilkanHuruf();
        });

        // Text-to-Speech
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(new Locale("id", "ID"));
                tts.setPitch(1.2f);
                tts.setSpeechRate(0.9f);
            }
        });
    }

    private void tampilkanHuruf() {
        txtHuruf.setText(hurufList[currentIndex]);
        imgHuruf.setImageResource(gambarHuruf[currentIndex]);
        speak(hurufList[currentIndex]);
    }

    private void speak(String text) {
        if (tts != null) {
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
        }
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}



