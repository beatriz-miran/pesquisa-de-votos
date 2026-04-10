package com.example.pesquisa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.CheckBox;
import android.widget.Toast;

public class problemas extends AppCompatActivity {

    ProblemaCidade problemaCidade = new ProblemaCidade();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_problemas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        CheckBox chekBoxEdu = findViewById(R.id.chekBoxEdu);
        CheckBox chekBoxInfra = findViewById(R.id.chekBoxInfra);
        CheckBox chekBoxMobi = findViewById(R.id.chekBoxMobi);
        CheckBox chekBoxSau = findViewById(R.id.chekBoxSau);
        CheckBox chekBoxSeg = findViewById(R.id.chekBoxSeg);
        CheckBox chekBoxEsgoto = findViewById(R.id.chekBoxSeg2);
        CheckBox chekBoxMoradia = findViewById(R.id.chekBoxSeg3);
        CheckBox chekBoxDesemprego = findViewById(R.id.chekBoxSeg4);
        Button btnProx = findViewById(R.id.btnProx);
        Button btnVoltar = findViewById(R.id.btnVoltar);


        View.OnClickListener limitarCheck = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int count = 0;

                if (chekBoxEdu.isChecked()) count++;
                if (chekBoxInfra.isChecked()) count++;
                if (chekBoxMobi.isChecked()) count++;
                if (chekBoxSau.isChecked()) count++;
                if (chekBoxSeg.isChecked()) count++;
                if (chekBoxEsgoto.isChecked()) count++;
                if (chekBoxMoradia.isChecked()) count++;
                if (chekBoxDesemprego.isChecked()) count++;

                if (count > 3) {
                    ((CheckBox) v).setChecked(false);
                    Toast.makeText(problemas.this, "Selecione no máximo 3 opções", Toast.LENGTH_SHORT).show();
                }
            }
        };
        chekBoxEdu.setOnClickListener(limitarCheck);
        chekBoxInfra.setOnClickListener(limitarCheck);
        chekBoxMobi.setOnClickListener(limitarCheck);
        chekBoxSau.setOnClickListener(limitarCheck);
        chekBoxSeg.setOnClickListener(limitarCheck);
        chekBoxEsgoto.setOnClickListener(limitarCheck);
        chekBoxMoradia.setOnClickListener(limitarCheck);
        chekBoxDesemprego.setOnClickListener(limitarCheck);




        btnProx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (chekBoxEdu.isChecked()) ProblemaCidade.educacao++;
                if (chekBoxInfra.isChecked()) ProblemaCidade.infra++;
                if (chekBoxMobi.isChecked()) ProblemaCidade.mobilidade++;
                if (chekBoxSau.isChecked()) ProblemaCidade.saude++;
                if (chekBoxSeg.isChecked()) ProblemaCidade.seguranca++;
                if (chekBoxEsgoto.isChecked()) ProblemaCidade.esgoto++;
                if (chekBoxMoradia.isChecked()) ProblemaCidade.moradia++;
                if (chekBoxDesemprego.isChecked()) ProblemaCidade.desemprego++;

                Intent i = new Intent(problemas.this, dadosEntrevistado.class);
                startActivity(i);
                finish();
            }
        });



    }

}