package com.example.swiatecznememory;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    private String[] symbols = {
            "🎄", "🎁", "🎅", "🎄", "🎁", "🎅"
    };

    private Button[] cards = new Button[6];

    private TextView txtMoves;
    private TextView txtPairs;

    private int firstCard = -1;
    private int secondCard = -1;
    private boolean isBusy = false;
    private int finds = 0;
    private int attempts = 0;
    private Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cards[0] = findViewById(R.id.card0);
        cards[1] = findViewById(R.id.card1);
        cards[2] = findViewById(R.id.card2);
        cards[3] = findViewById(R.id.card3);
        cards[4] = findViewById(R.id.card4);
        cards[5] = findViewById(R.id.card5);
        txtMoves = findViewById(R.id.txtMoves);
        txtPairs = findViewById(R.id.txtPairs);

        Collections.shuffle(Arrays.asList(symbols));

        for(int i=0; i<cards.length; i++){
            final int index = i;
            cards[i].setOnClickListener(v -> {
                flipCard(index);
            });
        }

        Button newGame = findViewById(R.id.btnNewGame);
        newGame.setOnClickListener(v -> {
            newGame();
        });

    }

    private void newGame(){
        for(Button button: cards){
            button.setText("?");
        }
        isBusy = false;
        finds = 0;
        attempts = 0;
        secondCard = -1;
        firstCard = -1;
        txtMoves.setText("Liczba prób: 0");
        txtPairs.setText("Znalezione pary 0 / 3");
        for(Button b: cards){
            b.setEnabled(true);
        }

        Collections.shuffle(Arrays.asList(symbols));
    }

    private void flipCard(int index){
        if (isBusy || index == firstCard){
            return;
        }
        cards[index].setText(symbols[index]);

        if(firstCard == -1){
            firstCard = index;
        }else{
            secondCard = index;
            checkPair();
        }

    }

    private void checkPair() {

        isBusy = true;
        attempts++;
        txtMoves.setText(String.format("Liczba prób: %d", attempts));

        if(symbols[firstCard].equals(symbols[secondCard])){
            cards[firstCard].setEnabled(false);
            cards[secondCard].setEnabled(false);
            finds++;
            txtPairs.setText(String.format("Znalezione pary: %d / 3", finds));
            firstCard = -1;
            secondCard = -1;
            isBusy = false;

            if(finds == cards.length / 2){
                showDialog();
            }
        }else{
            handler.postDelayed(() -> {
                cards[firstCard].setText("?");
                cards[secondCard].setText("?");
                firstCard = -1;
                secondCard = -1;
                isBusy = false;
            }, 1000);

        }



    }


    private void showDialog(){

        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle("Gratulacje");
        builder.setMessage(String.format("Odnaleziono wszystkie pary \n Liczba prób %d \n Wesołych Świąt!", attempts));
        builder.setPositiveButton("Nowa gra", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                newGame();
            }
        });
        builder.setNegativeButton("Zamknij", null);
        builder.setCancelable(false);
        builder.show();
    }
}