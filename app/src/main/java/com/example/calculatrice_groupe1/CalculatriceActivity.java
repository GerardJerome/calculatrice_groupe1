package com.example.calculatrice_groupe1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculatriceActivity extends AppCompatActivity {

    private Button bouton0;
    private Button bouton1;
    private Button bouton2;
    private Button bouton3;
    private Button bouton4;
    private Button bouton5;
    private Button bouton6;
    private Button bouton7;
    private Button bouton8;
    private Button bouton9;

    private TextView textViewCalcul;




    @Override
    protected void onCreate(Bundle savedInstanceState) {



        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculatrice);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        bouton0 = findViewById(R.id.button_0);
        bouton1 = findViewById(R.id.button_1);
        bouton2 = findViewById(R.id.button_2);
        bouton3 = findViewById(R.id.button_3);
        bouton4 = findViewById(R.id.button_4);
        bouton5 = findViewById(R.id.button_5);
        bouton6 = findViewById(R.id.button_6);
        bouton7 = findViewById(R.id.button_7);
        bouton8 = findViewById(R.id.button_8);
        bouton9 = findViewById(R.id.button_9);

        textViewCalcul= findViewById(R.id.textViewCalcul);
        bouton0.setOnClickListener(v-> textViewCalcul.append("0"));
        bouton1.setOnClickListener(v-> textViewCalcul.append("1"));
        bouton2.setOnClickListener(v-> textViewCalcul.append("2"));
        bouton3.setOnClickListener(v-> textViewCalcul.append("3"));
        bouton4.setOnClickListener(v-> textViewCalcul.append("4"));
        bouton5.setOnClickListener(v-> textViewCalcul.append("5"));
        bouton6.setOnClickListener(v-> textViewCalcul.append("6"));
        bouton7.setOnClickListener(v-> textViewCalcul.append("7"));
        bouton8.setOnClickListener(v-> textViewCalcul.append("8"));
        bouton9.setOnClickListener(v-> textViewCalcul.append("9"));
    }

}