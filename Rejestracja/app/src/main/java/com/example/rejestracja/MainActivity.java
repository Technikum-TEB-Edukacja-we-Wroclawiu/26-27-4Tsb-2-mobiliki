package com.example.rejestracja;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.time.LocalDate;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Random random = new Random();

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

        RadioGroup radioGroup = findViewById(R.id.radioGroup);
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                ImageView imageView = findViewById(R.id.image);
                if(checkedId == R.id.small){
                    imageView.setImageResource(R.mipmap.small);
                }else if(checkedId == R.id.medium){
                    imageView.setImageResource(R.mipmap.medium);
                }else{
                    imageView.setImageResource(R.mipmap.huge);
                }
            }
        });

        Button button = findViewById(R.id.button);
        button.setOnClickListener(v -> {
            int day = random.nextInt(100, 1001);
            LocalDate localDate = LocalDate.now();
            localDate = localDate.plusDays(day);

            TextView textView = findViewById(R.id.result);
            textView.setText(String.format("Termin wizyty %s", localDate.toString()));
        });
    }
}