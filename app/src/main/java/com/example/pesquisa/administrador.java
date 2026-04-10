package com.example.pesquisa;

import static com.example.pesquisa.Votos.votoBranco;
import static com.example.pesquisa.Votos.votoCelso;
import static com.example.pesquisa.Votos.votoErick;
import static com.example.pesquisa.Votos.votoGret;
import static com.example.pesquisa.Votos.votoInes;
import static com.example.pesquisa.Votos.votoMaicon;
import static com.example.pesquisa.Votos.votoNS;
import static com.example.pesquisa.Votos.votoNulo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class administrador extends AppCompatActivity {

    Votos votos = new Votos(votoBranco, votoNS, votoNulo, votoGret, votoCelso, votoMaicon, votoErick, votoInes);

     int total = Votos.votoInes +
                    Votos.votoMaicon +
                    Votos.votoErick +
                    Votos.votoCelso +
                    Votos.votoGret +
                    Votos.votoNulo +
                    Votos.votoBranco +
                    Votos.votoNS;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_administrador);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView txtPEnt = findViewById(R.id.txtPEnt);
        txtPEnt.setText(String.valueOf(total));


        Button btnVoltarMenu = findViewById(R.id.btnVoltarMenu);
        btnVoltarMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(administrador.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });

        Button btnResult = findViewById(R.id.btnResultado);
        btnResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(administrador.this, resultado.class);
                startActivity(i);
                finish();
            }
        });


    }
}