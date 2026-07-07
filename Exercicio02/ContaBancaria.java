package ContaBancaria;

public class ContaBancaria {

    private int numero;
    private String titular;
    private double saldo;

    public void cadastrar(int numero, String titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void sacar(double valor) {

        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado com sucesso.");
        } else {
            System.out.println("Saldo insuficiente.");
        }

    }

    public double consultarSaldo() {
        return saldo;
    }

    public void exibirDados() {

        System.out.println("Número: " + numero);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: R$ " + saldo);

    }

}