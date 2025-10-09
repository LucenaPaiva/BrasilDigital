package model;

public abstract class Conta {
    protected int numero;
    protected String cliente;
    protected double saldo;

    public Conta(String cliente, int numero) {
        this.cliente = cliente;
        this.numero = numero;
        this.saldo = 0.0;
    }

    public String getCliente() {
        return cliente;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("\nDepósito realizado com sucesso.");
        } else {
            System.out.println("\nValor inválido para depósito.");
        }
    }

    // Métodos abstratos: obrigatórios nas subclasses
    public abstract boolean sacar(double valor);
    public abstract boolean transferir(Conta destino, double valor);

    // Método para exibir informações da conta
    public void exibirDados() {
        System.out.println("Número: " + numero);
        System.out.println("Cliente: " + cliente);
        System.out.println("Saldo: R$ " + String.format("%.2f", saldo));
        System.out.println("Tipo: " + this.getClass().getSimpleName());
        System.out.println("-----------------------------");
    }
}
