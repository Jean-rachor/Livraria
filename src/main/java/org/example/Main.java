package org.example;

import org.example.Livro;
import org.example.Pessoa;

public class Main {
    public static void main(String[] args) {
        Pessoa[]p = new Pessoa[2];
        Livro[]l = new Livro[3];

        p[0] = new Pessoa("Adriela", 17, "F");
            p[1] = new Pessoa("jorge", 19, "M");

        l[0] = new Livro("Verity", "Colleen Hoover", 320, p[0]);
        l[1] = new Livro("Diario de Anne Franke", "Anne frank", 365, p[1]);
        l[2] = new Livro("Cafe com Deus Pai", "ZEZÉ DI CMARGO", 456, p[0]);

        l[0].abrir();
        l[1].fechar();
        l[0].folhear(323);
        System.out.println(l[0].detalhes());
    }
}