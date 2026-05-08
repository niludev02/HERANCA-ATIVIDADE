package br.edu.tecprog.atividade1.view;
import br.edu.tecprog.atividade1.model.*;

public class Main {
    public static void main(String[] args) {

        Gerente gerente = new Gerente("Carlos Silva", 8000.00, "Vendas");
        Vendedor vendedor = new Vendedor("Ana Souza", 2500.00, 3.5);
        Faxineiro faxineiro = new Faxineiro("João Lima", 1800.00, "Noturno");

        System.out.println("=== EMPRESA XYZ ===\n");

        // Polimorfismo: todos são Funcionario
        Funcionario[] funcionarios = { gerente, vendedor, faxineiro };

        for (Funcionario f : funcionarios) {
            f.apresentar();
            f.baterPonto();
            System.out.println("Salário: R$" + f.getSalario());
            System.out.println("---");
        }

        System.out.println("\n=== MÉTODOS ESPECÍFICOS ===\n");
        gerente.fecharCaixa();
        vendedor.realizarVenda(1500.00);
        faxineiro.solicitarMaterial("Detergente e vassoura");
    }
}
