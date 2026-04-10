package com.example.pesquisa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        String admUsu = "adm";
        String admSen = "123";

        String entUsu = "ent";
        String entSen = "123";

        Button btnAcessar = findViewById(R.id.btnAcessar);
        Button btnLimpar = findViewById(R.id.btnLimpar);
        EditText edTextUsu = findViewById(R.id.edTextUsu);
        EditText edTextSen = findViewById(R.id.edTextSen);
        TextView txtErro = findViewById(R.id.txtErro);

        btnAcessar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            if (edTextUsu.getText().toString().equals(admUsu) && edTextSen.getText().toString().equals(admSen) ){
                Intent i = new Intent(MainActivity.this, administrador.class);
                startActivity(i);
                finish();
            }else if(edTextUsu.getText().toString().equals(entUsu) && edTextSen.getText().toString().equals(entSen) ){
                Intent i = new Intent(MainActivity.this, pesquisa.class);
                startActivity(i);
                finish();

            }else{
                txtErro.setText("Usuário ou senha estão incorretos. Tente novamente.");
            }
            }
        });

        btnLimpar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edTextUsu.setText("");
                edTextSen.setText("");
            }
        });
    }
}