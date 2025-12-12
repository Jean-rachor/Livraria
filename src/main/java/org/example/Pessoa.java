package org.example;

public class Pessoa {
    //atributos
    private String nome;
    private int idade;
    private String sexo;

    //metodo personalizado
    public void fazerNiver(){
        this.idade++;

    }

    //métodos construtor


    public Pessoa(String n, int i, String s) {
        this.nome = n;
        this.idade = i;
        this.sexo = s;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getSexo() {
        return sexo;
    }
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
}
