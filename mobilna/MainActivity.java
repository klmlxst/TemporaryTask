package com.egzamin.kosc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView[] widokiKosci = new ImageView[5];
    private Kosc[] kosci = new Kosc[5];
    private Button rzutButton;
    private TextView wynikTextView;
    private int[] idZasobowObrazow = {
        R.drawable.kosc0, R.drawable.kosc1, R.drawable.kosc2, 
        R.drawable.kosc3, R.drawable.kosc4, R.drawable.kosc5, R.drawable.kosc6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        widokiKosci[0] = findViewById(R.id.kosc1);
        widokiKosci[1] = findViewById(R.id.kosc2);
        widokiKosci[2] = findViewById(R.id.kosc3);
        widokiKosci[3] = findViewById(R.id.kosc4);
        widokiKosci[4] = findViewById(R.id.kosc5);

        rzutButton = findViewById(R.id.przyciskRzut);
        wynikTextView = findViewById(R.id.wynikTekst);

        for (int i = 0; i < 5; i++) {
            kosci[i] = new Kosc(0); 
            kosci[i].liczbaOczek = 0;
            kosci[i].idObrazu = 0;
            final int index = i;
            widokiKosci[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (kosci[index].czyDostepna) {
                        kosci[index].czyDostepna = false;
                        widokiKosci[index].setAlpha(0.5f);
                    } else {
                        kosci[index].czyDostepna = true;
                        widokiKosci[index].setAlpha(1.0f);
                    }
                }
            });
        }

        rzutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int suma = 0;
                for (int i = 0; i < 5; i++) {
                    kosci[i].rzut();
                    widokiKosci[i].setImageResource(idZasobowObrazow[kosci[i].idObrazu]);
                    suma += kosci[i].liczbaOczek;
                }
                wynikTextView.setText(String.valueOf(suma));
            }
        });
    }
}
