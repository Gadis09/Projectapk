package com.example.projectapk;

import android.app.Dialog;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class BuahActivity extends AppCompatActivity {

    private TextToSpeech tts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buah);
        

        // Inisialisasi TTS
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                // Atur bahasa ke Indonesia
                int result = tts.setLanguage(new Locale("id", "ID"));
                if (result == TextToSpeech.LANG_MISSING_DATA
                        || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    // Bahasa Indonesia tidak didukung
                    // Kamu bisa fallback ke bahasa default
                    tts.setLanguage(Locale.getDefault());
                }
                // Atur pitch dan kecepatan supaya suaranya ceria
                tts.setPitch(1.2f);      // naik sedikit agar ceria
                tts.setSpeechRate(0.9f); // agak lambat untuk jelas & ceria
            }
        });

        int[] buahIds = {
                R.id.img_apel, R.id.img_jeruk, R.id.img_kiwi, R.id.img_pir,
                R.id.img_mangga, R.id.img_stroberi, R.id.img_pisang, R.id.img_semangka,
                R.id.img_nanas, R.id.img_lemon, R.id.img_pepaya, R.id.img_anggur,
                R.id.img_jambu, R.id.img_melon, R.id.img_alpukat, R.id.img_ceri,
                R.id.img_delima, R.id.img_durian, R.id.img_salak, R.id.img_nangka
        };

        int[] imageRes = {
                R.drawable.apel, R.drawable.jeruk, R.drawable.kiwi, R.drawable.pir,
                R.drawable.mangga, R.drawable.stroberi, R.drawable.pisang, R.drawable.semangka,
                R.drawable.nanas, R.drawable.lemon, R.drawable.pepaya, R.drawable.anggur,
                R.drawable.jambu, R.drawable.melon, R.drawable.alpukat, R.drawable.ceri,
                R.drawable.delima, R.drawable.durian, R.drawable.salak, R.drawable.nangka
        };

        String[] namaBuah = {
                "Apel", "Jeruk", "Kiwi", "Pir",
                "Mangga", "Stroberi", "Pisang", "Semangka",
                "Nanas", "Lemon", "Pepaya", "Anggur",
                "Jambu", "Melon", "Alpukat", "Ceri",
                "Delima", "Durian", "Salak", "Nangka"
        };

        for (int i = 0; i < buahIds.length; i++) {
            int index = i;
            ImageView img = findViewById(buahIds[i]);
            img.setOnClickListener(v -> showPopupWithTTS(imageRes[index], namaBuah[index]));
        }
    }

    private void showPopupWithTTS(int imageRes, String namaBuah) {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_buah);

        ImageView imgPopup = dialog.findViewById(R.id.img_popup);
        TextView txtPopup = dialog.findViewById(R.id.txt_popup);

        imgPopup.setImageResource(imageRes);
        txtPopup.setText(namaBuah);

        // Ucapkan nama buah dengan TTS
        speak(namaBuah);

        dialog.setOnDismissListener(d -> {
            // hentikan TTS jika sedang berbicara
            if (tts != null) {
                tts.stop();
            }
        });

        dialog.show();
    }

    private void speak(String text) {
        if (tts != null) {
            // “queue flush” memastikan antrian suara sebelumnya dibatalkan
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
        }
    }

    @Override
    protected void onDestroy() {
        // Matikan TTS saat activity dihancurkan agar tidak memory leak
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}




