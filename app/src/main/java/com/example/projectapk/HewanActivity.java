package com.example.projectapk;

import android.app.Dialog;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class HewanActivity extends AppCompatActivity {

    private TextToSpeech tts;
    private int currentIndex = 0;

    private int[] hewanIds = {
            R.id.img_panda, R.id.img_kuda, R.id.img_ayam, R.id.img_bebek,
            R.id.img_kambing, R.id.img_sapi, R.id.img_merak, R.id.img_badak,
            R.id.img_belalang, R.id.img_kumbang, R.id.img_kalelawar, R.id.img_lalat,
            R.id.img_ulat, R.id.img_beruang, R.id.img_burung_hantu, R.id.img_gorila,
            R.id.img_tikus, R.id.img_iguana, R.id.img_cicak, R.id.img_kura
    };

    private int[] hewanImages = {
            R.drawable.panda, R.drawable.kuda, R.drawable.ayam, R.drawable.bebek,
            R.drawable.kambing, R.drawable.sapi, R.drawable.merak, R.drawable.badak,
            R.drawable.belalang, R.drawable.kumbang, R.drawable.kelelawar, R.drawable.lalat,
            R.drawable.ulat, R.drawable.beruang, R.drawable.burung_hantu, R.drawable.gorila,
            R.drawable.tikus, R.drawable.iguana, R.drawable.cicak, R.drawable.kura
    };

    private String[] namaHewan = {
            "Panda", "Kuda", "Ayam", "Bebek",
            "Kambing", "Sapi", "Merak", "Badak",
            "Belalang", "Kumbang", "Kelelawar", "Lalat",
            "Ulat", "Beruang", "Burung Hantu", "Gorila",
            "Tikus", "Iguana", "Cicak", "Kura-kura"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hewan);

        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                int result = tts.setLanguage(new Locale("id", "ID"));
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts.setLanguage(Locale.getDefault());
                }
                tts.setPitch(1.1f);
                tts.setSpeechRate(0.9f);
            }
        });

        // klik tiap gambar hewan
        for (int i = 0; i < hewanIds.length; i++) {
            int index = i;
            ImageView img = findViewById(hewanIds[i]);
            img.setOnClickListener(v -> showPopup(index));
        }

        // tombol kembali ke menu
        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());
    }

    private void showPopup(int index) {
        currentIndex = index;
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_hewan);

        ImageView imgPopup = dialog.findViewById(R.id.img_popup);
        TextView txtPopup = dialog.findViewById(R.id.txt_popup);
        ImageButton btnPrev = dialog.findViewById(R.id.btnPrev);
        ImageButton btnNext = dialog.findViewById(R.id.btnNext);
        ImageButton btnClose = dialog.findViewById(R.id.btnClose);

        tampilkanHewan(imgPopup, txtPopup);
        speak(namaHewan[currentIndex]);

        btnPrev.setOnClickListener(v -> {
            currentIndex = (currentIndex - 1 + hewanImages.length) % hewanImages.length;
            tampilkanHewan(imgPopup, txtPopup);
            speak(namaHewan[currentIndex]);
        });

        btnNext.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % hewanImages.length;
            tampilkanHewan(imgPopup, txtPopup);
            speak(namaHewan[currentIndex]);
        });

        btnClose.setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }

    private void tampilkanHewan(ImageView imgPopup, TextView txtPopup) {
        imgPopup.setImageResource(hewanImages[currentIndex]);
        txtPopup.setText(namaHewan[currentIndex]);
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



