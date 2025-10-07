package com.app.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Pytanie> pytania = new ArrayList<>();
    private Button buttonTak;
    private Button buttonNie;
    private Button nastepne;
    private int LIcznnikPytan;
    private TextView textViewPytanie;
    private ImageView imageViewPytanie;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        pytania.add(new Pytanie(R.drawable.beskidy,
                "Czy na obrazie są widoczne Alpy?",
                false,
                "To są Polskie góry między innymi na Śląsku"));

        pytania.add(new Pytanie(R.drawable.bieszczady,
                "Czy na zdjęciu są widoczne Bieszczady?",
                true,
                "To są polskie góry wysunięte najbardziej na wschód Polski"));
        pytania.add(new Pytanie(R.drawable.tatry,
                "Czy na zdjęciu są widoczne Himalaje",
                false,
                "Na zdjęciu są widoczne najwyższe góry w Polsce"));
        buttonNie= findViewById(R.id.buttonNie);
        buttonTak = findViewById(R.id.buttonTak);
        textViewPytanie = findViewById(R.id.textViewPytanie);
        imageViewPytanie = findViewById(R.id.imageView);
        nastepne = findViewById(R.id.button4);
        wyswietlPytanie(0);
nastepne.setOnClickListener(
        new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LIcznnikPytan++;
                if (LIcznnikPytan<pytania.size())
                wyswietlPytanie(LIcznnikPytan);
            }
        });

        buttonTak.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        private void sprawdzPytanie(){
                        }
                    }
                }
        );

        }

        private void wyswietlPytanie(int ktorePytanie){
            textViewPytanie.setText(pytania.get(ktorePytanie).getTrescPytania());
            imageViewPytanie.setImageResource(pytania.get(ktorePytanie).getIdObrazka());
        }
    private void sprawdzOdpowiedz (int LIcznnikPytan, boolean bool){
        }

    }