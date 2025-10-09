package model;

public class ContaCorrente extends Conta implements ITributavel {

    public ContaCorrente(String cliente, int numero) {
        super(cliente, numero);
    }

    @Override
    public boolean sacar(double valor) {
        double taxa = valor * 0.05;
        double total = valor + taxa;
        
        if (saldo >= total) {
            saldo -= total;
            System.out.println("Saque realizado com sucesso. Taxa de R$ " + String.format("%.2f", taxa) + " aplicada.");
            return true;
        } else {
            System.out.println("Saldo insuficiente para saque com taxa.");
            return false;
        }
    }

    @Override
    public boolean transferir(Conta destino, double valor) {
        double taxa = valor * 0.05;
        double total = valor + taxa;

        if (saldo >= total) {
            saldo -= total;
            destino.depositar(valor);
            System.out.println("Transferência realizada com sucesso. Taxa de R$ " + String.format("%.2f", taxa) + " aplicada.");
            return true;
        } else {
            System.out.println("Saldo insuficiente para transferência com taxa.");
            return false;
        }
    }

    @Override
    public double calculaTributos() {
        return saldo * 0.01;
    }
}
