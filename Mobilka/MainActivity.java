package com.quiz;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView obrazPytania;
    private TextView textTrescPytania;
    private RadioGroup radioGroupOdpowiedzi;
    private RadioButton radioA;
    private RadioButton radioB;
    private RadioButton radioC;
    private Button przyciskDalej;

    private PytanieZamkniete[] listaPytan;
    private int aktualnePytanieIndex = 0;
    private int liczbaPunktow = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicjalizujWidoki();
        inicjalizujPytania();
        wyswietlPytanie(aktualnePytanieIndex);

        przyciskDalej.setOnClickListener(v -> obsluzPrzyciskDalej());
    }

    private void inicjalizujWidoki() {
        obrazPytania = findViewById(R.id.obrazPytania);
        textTrescPytania = findViewById(R.id.textTrescPytania);
        radioGroupOdpowiedzi = findViewById(R.id.radioGroupOdpowiedzi);
        radioA = findViewById(R.id.radioA);
        radioB = findViewById(R.id.radioB);
        radioC = findViewById(R.id.radioC);
        przyciskDalej = findViewById(R.id.przyciskDalej);
    }

    private void inicjalizujPytania() {
        listaPytan = new PytanieZamkniete[] {
            new PytanieZamkniete(
                "Które to schronisko?",
                "zad1",
                "Na Rysiance.",
                "Na Wielkiej Raczy.",
                "Na Wielkiej Rycerzowej.",
                'B'
            ),
            new PytanieZamkniete(
                "Które to schronisko?",
                "zad2",
                "Na Przysłopie pod Baranią Górą.",
                "Na Słowiańskim Wierchu.",
                "Na Rycerzowej.",
                'A'
            ),
            new PytanieZamkniete(
                "Które to schronisko?",
                "zad3",
                "Na Klimczoku.",
                "Na Błatniej.",
                "Na Szyndzielni.",
                'C'
            )
        };
    }

    private void wyswietlPytanie(int index) {
        PytanieZamkniete pytanie = listaPytan[index];

        int idObrazka = getResources().getIdentifier(
            pytanie.getNazwaPliku(), "drawable", getPackageName()
        );
        obrazPytania.setImageResource(idObrazka);

        textTrescPytania.setText(pytanie.getTrescPytania());
        radioA.setText(pytanie.getOdpowiedzA());
        radioB.setText(pytanie.getOdpowiedzB());
        radioC.setText(pytanie.getOdpowiedzC());

        radioGroupOdpowiedzi.clearCheck();
    }

    private void obsluzPrzyciskDalej() {
        int zaznaczoneId = radioGroupOdpowiedzi.getCheckedRadioButtonId();

        if (zaznaczoneId != -1) {
            char wybrana = pobierzZnakOdpowiedzi(zaznaczoneId);
            boolean poprawna = listaPytan[aktualnePytanieIndex].sprawdzOdpowiedz(wybrana);

            if (poprawna) {
                liczbaPunktow++;
                Toast.makeText(this, "Poprawna! Punkty: " + liczbaPunktow, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Niepoprawna. Punkty: " + liczbaPunktow, Toast.LENGTH_SHORT).show();
            }
        }

        aktualnePytanieIndex = (aktualnePytanieIndex + 1) % listaPytan.length;
        wyswietlPytanie(aktualnePytanieIndex);
    }

    private char pobierzZnakOdpowiedzi(int radioId) {
        if (radioId == R.id.radioA) return 'A';
        if (radioId == R.id.radioB) return 'B';
        return 'C';
    }
}
