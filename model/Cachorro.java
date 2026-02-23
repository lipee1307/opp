package model;

public class Pessoa {

    private String nome;
    private int idade;
    private int altura;

    public Cachorro (String nome, int idade, int altura){
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;
    }

    public void falar(){
        System.out.printIn("Olá");
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    
}