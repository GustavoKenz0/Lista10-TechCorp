package br.com.techcorp.main;

import br.com.techcorp.model.ControleDeAcesso;
import br.com.techcorp.model.Funcionario;

public class MainTechCorp {
    public static void main(String[] args) {
        ControleDeAcesso  controleDeAcesso = new ControleDeAcesso();

        Funcionario f1 = new Funcionario("T-001", "Alice", null);
        Funcionario f2 = new Funcionario("T-001", "Alice Duplicada", null);

        //Catraca
        controleDeAcesso.registrarPassagem(f1);
        controleDeAcesso.registrarPassagem(f2);

        //SalaSegura
        controleDeAcesso.concederAcessoSala(f1);
        controleDeAcesso.concederAcessoSala(f2);

    }
}
