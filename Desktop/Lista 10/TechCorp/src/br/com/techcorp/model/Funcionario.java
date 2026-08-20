package br.com.techcorp.model;

import java.util.Objects;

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

    //Equals
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Funcionario that = (Funcionario) o;
        return Objects.equals(matricula, that.matricula);
    }

    //HashCode
    @Override
    public int hashCode() {
        return Objects.hashCode(matricula);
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
