package br.com.techcorp.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ControleDeAcesso {
    List<Funcionario> historicoCatraca = new ArrayList<>();
    Set<Funcionario> autorizadosSalaSegura = new HashSet<>();

    //Registra quantos funcionarios passaram pela catraca
    public void registrarPassagem(Funcionario f) {
        historicoCatraca.add(f);
    }

    public void concederAcessoSala(Funcionario f) {
        if(autorizadosSalaSegura.contains(f)) {
            System.out.println("Aviso: Matrícula já registrada na sala. Acesso não permitido.");
        } else {
            autorizadosSalaSegura.add(f);
            System.out.println("Acesso liberado para sala segura");
        }
    }

}
