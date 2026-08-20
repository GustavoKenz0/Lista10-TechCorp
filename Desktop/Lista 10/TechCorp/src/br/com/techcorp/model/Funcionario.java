package br.com.techcorp.model;

public class Funcionario {
    private String matricula;
    private String nome;
    private String cargo;

    //CONSTRUTOR
    public Funcionario(String matricula, String nome, String cargo) {
        this.matricula = matricula;
        this.nome = nome;
        this.cargo = cargo;
    }

    //GETTERS
    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }
}
