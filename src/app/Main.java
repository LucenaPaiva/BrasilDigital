package app;

import service.Banco;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Banco banco = new Banco();
        int opcao;

        do {
            System.out.println("\n=== Brasil Digital - Menu Principal ===\n");
            System.out.println("1. Criar Conta");
            System.out.println("2. Realizar Depósito");
            System.out.println("3. Realizar Saque");
            System.out.println("4. Realizar Transferência");
            System.out.println("5. Listar Contas");
            System.out.println("6. Calcular Total de Tributos");
            System.out.println("7. Sair");
            System.out.print("\nEscolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    banco.criarConta(scanner);
                    break;
                case 2:
                    banco.realizarDeposito(scanner);
                    break;
                case 3:
                    banco.realizarSaque(scanner);
                    break;
                case 4:
                    banco.realizarTransferencia(scanner);
                    break;
                case 5:
                    banco.listarContas();
                    break;
                case 6:
                    banco.calcularTributos();
                    break;
                case 7:
                    System.out.println("\nEncerrando o sistema. Obrigado por usar o Brasil Digital!");
                    break;
                default:
                    System.out.println("\nOpção inválida. Tente novamente.");
            }
        } while (opcao != 7);

        scanner.close();
    }
}
