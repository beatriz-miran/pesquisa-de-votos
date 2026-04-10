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
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class pesquisaEstimulada extends AppCompatActivity implements View.OnClickListener {
    Votos votos = new Votos(votoBranco, votoNS, votoNulo, votoGret, votoCelso, votoMaicon, votoErick, votoInes);
    int candidatoSelecionado = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pesquisa_estimulada);

        Button btnCand = findViewById(R.id.btnCand);
        Button btnCand1 = findViewById(R.id.btnCand1);
        Button btnCand2 = findViewById(R.id.btnCand2);
        Button btnCand3 = findViewById(R.id.btnCand3);
        Button btnCand4 = findViewById(R.id.btnCand4);
        Button btnNulo = findViewById(R.id.btnNulo);
        Button btnNS = findViewById(R.id.btnNS);
        Button btnBranco = findViewById(R.id.btnBranco);
        Button btnProxPas = findViewById(R.id.btnProxPas);
        Button btnVoltarMen = findViewById(R.id.btnVoltarMen);

        // Clique nos candidatos
        btnCand.setOnClickListener(this);
        btnCand1.setOnClickListener(this);
        btnCand2.setOnClickListener(this);
        btnCand3.setOnClickListener(this);
        btnCand4.setOnClickListener(this);
        btnNulo.setOnClickListener(this);
        btnNS.setOnClickListener(this);
        btnBranco.setOnClickListener(this);

        // Botão AVANÇAR / FINALIZAR
        btnProxPas.setOnClickListener(v -> {

            if (candidatoSelecionado == -1) {
                Toast.makeText(this, "Selecione uma opção!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (candidatoSelecionado == R.id.btnCand) {
                Votos.votoInes++;
            } else if (candidatoSelecionado == R.id.btnCand1) {
                Votos.votoMaicon++;
            } else if (candidatoSelecionado == R.id.btnCand2) {
                Votos.votoErick++;
            } else if (candidatoSelecionado == R.id.btnCand3) {
                Votos.votoCelso++;
            } else if (candidatoSelecionado == R.id.btnCand4) {
                Votos.votoGret++;
            } else if (candidatoSelecionado == R.id.btnNulo) {
                Votos.votoNulo++;
            } else if (candidatoSelecionado == R.id.btnBranco) {
                Votos.votoBranco++;
            } else if (candidatoSelecionado == R.id.btnNS) {
                Votos.votoNS++;
            }
            Toast.makeText(this, "Voto registrado!", Toast.LENGTH_SHORT).show();

            candidatoSelecionado = -1; // reset

            Intent i = new Intent(pesquisaEstimulada.this, problemas.class);
            startActivity(i);
            finish();
        });

        btnVoltarMen.setOnClickListener(view -> {
            Intent i = new Intent(pesquisaEstimulada.this, pesquisa.class);
            startActivity(i);
            finish();
        });



    }

    @Override
    public void onClick(View v) {
        candidatoSelecionado = v.getId();
        Toast.makeText(this, "Selecionado!", Toast.LENGTH_SHORT).show();
    }
}