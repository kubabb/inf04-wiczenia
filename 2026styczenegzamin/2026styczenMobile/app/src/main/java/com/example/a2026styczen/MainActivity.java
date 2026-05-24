package com.example.a2026styczen;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageView[] obrazy = new ImageView[5];
    Kosc[] kosci = new Kosc[5];

    int[] grafiki = {
            R.drawable.kosc0,
            R.drawable.kosc1,
            R.drawable.kosc2,
            R.drawable.kosc3,
            R.drawable.kosc4,
            R.drawable.kosc5,
            R.drawable.kosc6
    };

    Button buttonRzut;
    TextView textWynik;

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

        obrazy[0] = findViewById(R.id.kosc1);
        obrazy[1] = findViewById(R.id.kosc2);
        obrazy[2] = findViewById(R.id.kosc3);
        obrazy[3] = findViewById(R.id.kosc4);
        obrazy[4] = findViewById(R.id.kosc5);

        buttonRzut = findViewById(R.id.buttonRzut);
        textWynik = findViewById(R.id.textWynik);

        for (int i = 0; i < 5; i++) {
            kosci[i] = new Kosc(0);
            obrazy[i].setImageResource(grafiki[0]);
            obrazy[i].setAlpha(1.0f);

            final int index = i;
            obrazy[i].setOnClickListener(v -> {
                if (kosci[index].czyDostepna) {
                    kosci[index].czyDostepna = false;
                    obrazy[index].setAlpha(0.5f);
                } else {
                    kosci[index].czyDostepna = true;
                    obrazy[index].setAlpha(1.0f);
                }
            });
        }

        textWynik.setText("0");

        buttonRzut.setOnClickListener(v -> {
            int suma = 0;

            for (int i = 0; i < 5; i++) {
                kosci[i].losuj();
                obrazy[i].setImageResource(grafiki[kosci[i].koscNumPng]);
                suma += kosci[i].koscNum;
            }

            textWynik.setText(String.valueOf(suma));
        });
    }
}