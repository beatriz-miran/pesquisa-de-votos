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

import android.widget.EditText;
import android.widget.Toast;
import java.util.ArrayList;

public class dadosEntrevistado extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dados_entrevistado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText edNome = findViewById(R.id.edTextNome);
        EditText edTel = findViewById(R.id.edTextTel);
        Button button = findViewById(R.id.button);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String nome = edNome.getText().toString().trim();
                String telefone = edTel.getText().toString().trim();

                if (nome.isEmpty() || telefone.isEmpty()) {
                    Toast.makeText(dadosEntrevistado.this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                    return;
                }

                ArrayList<String> problemasSelecionados = getIntent().getStringArrayListExtra("problemas");

                Entrevistado entrevistado = new Entrevistado(nome, telefone, problemasSelecionados);

                BancoDados.listaEntrevistados.add(entrevistado);

                Toast.makeText(dadosEntrevistado.this, "Entrevista salva!", Toast.LENGTH_SHORT).show();

                Intent i = new Intent(dadosEntrevistado.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });

    }
}