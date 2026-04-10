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
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class pesquisa extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pesquisa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Votos votos = new Votos(votoBranco, votoNS, votoNulo, votoGret, votoCelso, votoMaicon, votoErick, votoInes);

        final int[] candidatoSelecionado = {-1};

        Button btnEstimulada = findViewById(R.id.btnEstimuladaaa);
        Button btnVoltarMen2 = findViewById(R.id.btnVoltarMen2);
        EditText edTextPesqEspo = findViewById(R.id.edTextPesqEspo);

        btnEstimulada.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String texto = edTextPesqEspo.getText().toString().trim();

                if (texto.isEmpty()) {
                    edTextPesqEspo.setError("Preencha o candidato espontâneo!");
                    edTextPesqEspo.requestFocus();
                } else {

                    if (edTextPesqEspo.getText().toString().trim().equals("1")) {
                        Votos.votoInes++;
                    } else if (edTextPesqEspo.getText().toString().trim().equals("2")) {
                        Votos.votoMaicon++;
                    } else if (edTextPesqEspo.getText().toString().trim().equals("3")) {
                        Votos.votoErick++;
                    } else if (edTextPesqEspo.getText().toString().trim().equals("4")) {
                        Votos.votoCelso++;
                    } else if (edTextPesqEspo.getText().toString().trim().equals("5")) {
                        Votos.votoGret++;
                    } else if (edTextPesqEspo.getText().toString().trim().equals("6")) {
                        Votos.votoNulo++;
                    } else if (edTextPesqEspo.getText().toString().trim().equals("7")) {
                        Votos.votoBranco++;
                    } else if (edTextPesqEspo.getText().toString().trim().equals("8")) {
                        Votos.votoNS++;
                    }

                    Toast.makeText(getApplicationContext(), "Voto registrado!", Toast.LENGTH_SHORT).show();

                    Intent i = new Intent(pesquisa.this, pesquisaEstimulada.class);
                    startActivity(i);
                    finish();

                }
            }


        });


        btnVoltarMen2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(pesquisa.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });

    }
}