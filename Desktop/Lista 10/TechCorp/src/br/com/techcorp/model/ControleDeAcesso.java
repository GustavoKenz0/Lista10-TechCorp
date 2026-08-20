package br.com.techcorp.model;

import java.util.List;
import java.util.Set;

public class ControleDeAcesso {
    List<Funcionario> historicoCatraca;
    Set<Funcionario> autorizadosSalaSegura;

    //Registra quantos funcionarios passaram pela catraca
    public void registrarPassagem(Funcionario f) {
        historicoCatraca.add(f);
    }

    public void concederAcessoSala(Funcionario f) {
        if(autorizadosSalaSegura.contains(f)) {
            System.out.println("Acesso liberado para sala segura");
        } else {
            System.out.println("Aviso: Matrícula já registrada na sala. Acesso não permitido.");
        }
    }

}
