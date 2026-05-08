
package br.edu.tecprog.exercicio3.model;
import java.util.Scanner;

public class TesteAutenticacao {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        SistemaDeSeguranca sistema = new SistemaDeSeguranca();

        System.out.println("=== SISTEMA DE SEGURANÇA ===");

        // Loop até conseguir fazer login
        while (!sistema.isAutenticado()) {
            System.out.print("Usuário: ");
            String usuario = scanner.nextLine();

            System.out.print("Senha: ");
            String senha = scanner.nextLine();

            sistema.login(usuario, senha);
        }

        // Usuário autenticado — menu pós-login
        System.out.println("\nO que deseja fazer?");
        System.out.println("1 - Logout");
        System.out.println("2 - Sair sem logout");
        System.out.print("Opção: ");

        int opcao = Integer.parseInt(scanner.nextLine());

        if (opcao == 1) {
            sistema.logout();
        } else {
            System.out.println("Encerrando sem logout...");
        }

        scanner.close();
    }
}
