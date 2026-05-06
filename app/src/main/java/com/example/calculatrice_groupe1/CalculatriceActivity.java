package com.example.calculatrice_groupe1;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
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
    private Button boutonAdd;
    private Button boutonSubstract;
    private Button boutonMultiply;
    private Button boutonDivide;

    private TextView textViewCalcul;
    private Double premierElement = 0D;
    private Double deuxiemeElement= 0D;
    private Double resultat;
    private TypeOperation typeOperation;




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
        boutonMultiply = findViewById(R.id.button_multiply);
        boutonAdd = findViewById(R.id.button_add);
        boutonSubstract = findViewById(R.id.button_substract);
        boutonDivide = findViewById(R.id.button_divide);

        textViewCalcul= findViewById(R.id.textViewCalcul);
        bouton0.setOnClickListener(v-> appuieBoutonChiffre(0));
        bouton1.setOnClickListener(v-> appuieBoutonChiffre(1));
        bouton2.setOnClickListener(v-> appuieBoutonChiffre(2));
        bouton3.setOnClickListener(v-> appuieBoutonChiffre(3));
        bouton4.setOnClickListener(v-> appuieBoutonChiffre(4));
        bouton5.setOnClickListener(v-> appuieBoutonChiffre(5));
        bouton6.setOnClickListener(v-> appuieBoutonChiffre(6));
        bouton7.setOnClickListener(v-> appuieBoutonChiffre(7));
        bouton8.setOnClickListener(v-> appuieBoutonChiffre(8));
        bouton9.setOnClickListener(v-> appuieBoutonChiffre(9));
        boutonDivide.setOnClickListener(v -> textViewCalcul.append("/"));
        boutonAdd.setOnClickListener(v -> textViewCalcul.append("+"));
        boutonSubstract.setOnClickListener(v-> textViewCalcul.append("-"));
        boutonMultiply.setOnClickListener(v-> textViewCalcul.append("x"));
    }

    public void appuieBoutonTypeOperation(TypeOperation typeOperation){

    }

    private void appuieBoutonChiffre(Integer chiffre){
        if(typeOperation ==null ){
            premierElement = 10*premierElement + chiffre;
        }else{
            deuxiemeElement = 10*deuxiemeElement +chiffre;
        }
        majTextView();
    }

    private void majTextView() {
        if(typeOperation==null){
            textViewCalcul.setText(premierElement.toString());
        }else{
            textViewCalcul.setText(premierElement + typeOperation.getSymbole() + deuxiemeElement);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.monmenu,menu);
        MenuItem boutonRaz = menu.findItem(R.id.menu_raz);
        boutonRaz.setOnMenuItemClickListener(item -> {
            textViewCalcul.setText("");
         return true;
        });
        return super.onCreateOptionsMenu(menu);

    }
}