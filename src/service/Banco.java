package service;

import model.*;
import util.GeradorNumeroConta;

import java.util.ArrayList;
import java.util.Scanner;

public class Banco {
    private ArrayList<Conta> contas = new ArrayList<>();

    public void criarConta(Scanner scanner) {
    	System.out.println("\n=== Opção 1 - Cadastro de Conta ===\n");
        System.out.print("Digite o nome do cliente: ");
        String nome = scanner.nextLine();

        System.out.println("\nEscolha o tipo de conta:");
        System.out.println("1. Conta Corrente");
        System.out.println("2. Conta Poupança");
        int tipo = scanner.nextInt();
        scanner.nextLine(); // Limpa o buffer

        int numero = GeradorNumeroConta.gerar();

        Conta novaConta;
        if (tipo == 1) {
            novaConta = new ContaCorrente(nome, numero);
        } else if (tipo == 2) {
            novaConta = new ContaPoupanca(nome, numero);
        } else {
            System.out.println("\nTipo inválido. Conta não criada.");
            return;
        }

        contas.add(novaConta);
        System.out.println("\nConta criada com sucesso! Número da conta: " + numero);
    }

    public void realizarDeposito(Scanner scanner) {
    	System.out.println("\n=== Opção 2 - Depósito ===\n");
        System.out.print("Digite o número da conta: ");
        int numero = scanner.nextInt();
        System.out.print("Digite o valor do depósito: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        Conta conta = buscarConta(numero);
        if (conta != null) {
            conta.depositar(valor);
        } else {
            System.out.println("Conta não encontrada.");
        }
    }

    public void realizarSaque(Scanner scanner) {
    	System.out.println("\n=== Opção 3 - Saque ===\n");
        System.out.print("Digite o número da conta: ");
        int numero = scanner.nextInt();
        System.out.print("Digite o valor do saque: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        Conta conta = buscarConta(numero);
        if (conta != null) {
            conta.sacar(valor);
        } else {
            System.out.println("Conta não encontrada.");
        }
    }

    public void realizarTransferencia(Scanner scanner) {
    	System.out.println("\n=== Opção 4 - Transferência Bancária ===\n");
        System.out.print("Digite o número da conta de origem: ");
        int origem = scanner.nextInt();
        System.out.print("Digite o número da conta de destino: ");
        int destino = scanner.nextInt();
        System.out.print("Digite o valor da transferência: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        Conta contaOrigem = buscarConta(origem);
        Conta contaDestino = buscarConta(destino);

        if (contaOrigem != null && contaDestino != null) {
            contaOrigem.transferir(contaDestino, valor);
        } else {
            System.out.println("\nConta de origem ou destino não encontrada.");
        }
    }

    public void listarContas() {
    	System.out.println("\n=== Opção 5 - Contas cadastradas ===\n");
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
        } else {
            for (Conta conta : contas) {
                conta.exibirDados();
            }
        }
    }

    public void calcularTributos() {
        double totalTributos = 0.0;

        for (Conta conta : contas) {
            if (conta instanceof ITributavel) {
                ITributavel tributavel = (ITributavel) conta;
                totalTributos += tributavel.calculaTributos();
            }
        }
        System.out.println("\n=== Opção 6 - Tributos ===\n");
        System.out.println("Total de tributos a recolher: R$ " + String.format("%.2f", totalTributos));
    }

    private Conta buscarConta(int numero) {
        for (Conta conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }
}
