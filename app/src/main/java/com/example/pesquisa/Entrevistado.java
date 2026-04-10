package com.example.pesquisa;
import java.util.ArrayList;
public class Entrevistado {

        public String nome;
        public String telefone;
        public ArrayList<String> problemas;

        public Entrevistado(String nome, String telefone, ArrayList<String> problemas) {
            this.nome = nome;
            this.telefone = telefone;
            this.problemas = problemas;
        }

    public Entrevistado() {

    }
}

