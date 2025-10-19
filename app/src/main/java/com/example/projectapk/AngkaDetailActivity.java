package com.example.projectapk;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class AngkaDetailActivity extends AppCompatActivity {

    private TextToSpeech tts;
    private int currentNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_abjad_detail);

        ImageView imgAngka = findViewById(R.id.imgHuruf);
        TextView txtAngka = findViewById(R.id.txtHuruf);
        ImageButton btnPrev = findViewById(R.id.btnPrev);
        ImageButton btnNext = findViewById(R.id.btnNext);

        currentNumber = Integer.parseInt(getIntent().getStringExtra("angka"));

        // Inisialisasi TTS
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(new Locale("id", "ID"));
                tts.setPitch(1.2f);
                tts.setSpeechRate(0.9f);
                speakNumber();
            }
        });

        updateUI(imgAngka, txtAngka);

        btnPrev.setOnClickListener(v -> {
            currentNumber = currentNumber > 1 ? currentNumber - 1 : 100;
            updateUI(imgAngka, txtAngka);
            speakNumber();
        });

        btnNext.setOnClickListener(v -> {
            currentNumber = currentNumber < 100 ? currentNumber + 1 : 1;
            updateUI(imgAngka, txtAngka);
            speakNumber();
        });
    }

    private void updateUI(ImageView img, TextView txt) {
        txt.setText(String.valueOf(currentNumber));
        img.setImageResource(R.drawable.bg_circle_white); // placeholder (bisa ganti gambar angka)
    }

    private void speakNumber() {
        if (tts != null)
            tts.speak(String.valueOf(currentNumber), TextToSpeech.QUEUE_FLUSH, null, null);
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

