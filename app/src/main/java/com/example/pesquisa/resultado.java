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

public class resultado extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resultado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnVoltar = findViewById(R.id.btnRetornar);
        btnVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(resultado.this, administrador.class);
                startActivity(i);
                finish();
            }
        });

        TextView txtVot = findViewById(R.id.txtVot);
        TextView txtInes = findViewById(R.id.txtInes);
        TextView txtGret = findViewById(R.id.txtGret);
        TextView txtCelso = findViewById(R.id.txtCelso);
        TextView txtMaicon = findViewById(R.id.txtMaicon);
        TextView txtErick = findViewById(R.id.txtErick);

        Votos votos = new Votos(votoBranco, votoNS, votoNulo, votoGret, votoCelso, votoMaicon, votoErick, votoInes);

        int total = Votos.votoInes +
                Votos.votoMaicon +
                Votos.votoErick +
                Votos.votoCelso +
                Votos.votoGret +
                Votos.votoNulo +
                Votos.votoBranco +
                Votos.votoNS;

        txtVot.setText(String.valueOf(total));

        txtInes.setText(String.valueOf(votoInes));
        txtMaicon.setText(String.valueOf(votoMaicon));
        txtErick.setText(String.valueOf(votoErick));
        txtCelso.setText(String.valueOf(votoCelso));
        txtGret.setText(String.valueOf(votoGret));
    }


}