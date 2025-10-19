package com.example.projectapk;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class HewanDetailActivity extends AppCompatActivity {

    private ImageView imgHewan;
    private TextView txtHewan;
    private ImageButton btnPrev, btnNext;
    private Button btnBackToList;
    private TextToSpeech tts;
    private int currentIndex = 0;

    private int[] hewanImages = {
            R.drawable.panda, R.drawable.kuda, R.drawable.ayam,
            R.drawable.bebek, R.drawable.kambing, R.drawable.sapi,
            R.drawable.merak, R.drawable.badak, R.drawable.belalang,
            R.drawable.kumbang, R.drawable.kelelawar, R.drawable.lalat,
            R.drawable.ulat, R.drawable.beruang, R.drawable.burung_hantu,
            R.drawable.gorila, R.drawable.tikus, R.drawable.iguana,
            R.drawable.cicak, R.drawable.kura
    };

    private String[] namaHewan = {
            "Panda", "Kuda", "Ayam", "Bebek", "Kambing", "Sapi",
            "Merak", "Badak", "Belalang", "Kumbang", "Kelelawar", "Lalat",
            "Ulat", "Beruang", "Burung Hantu", "Gorila", "Tikus", "Iguana",
            "Cicak", "Kura-kura"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hewan_detail);

        imgHewan = findViewById(R.id.imgHewan);
        txtHewan = findViewById(R.id.txtHewan);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);
        btnBackToList = findViewById(R.id.btnBackToList);

        // Ambil posisi hewan yang dipilih
        currentIndex = getIntent().getIntExtra("index", 0);
        tampilkanHewan();

        // Inisialisasi TTS
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(new Locale("id", "ID"));
                tts.setPitch(1.2f);
                tts.setSpeechRate(0.9f);
                ucapkanNamaHewan();
            }
        });

        btnNext.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % hewanImages.length;
            tampilkanHewan();
            ucapkanNamaHewan();
        });

        btnPrev.setOnClickListener(v -> {
            currentIndex = (currentIndex - 1 + hewanImages.length) % hewanImages.length;
            tampilkanHewan();
            ucapkanNamaHewan();
        });

        btnBackToList.setOnClickListener(v -> finish());
    }

    private void tampilkanHewan() {
        imgHewan.setImageResource(hewanImages[currentIndex]);
        txtHewan.setText(namaHewan[currentIndex]);
    }

    private void ucapkanNamaHewan() {
        if (tts != null) {
            tts.speak(namaHewan[currentIndex], TextToSpeech.QUEUE_FLUSH, null, null);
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




