package dominio;

import java.util.Locale;

public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    public void setTitular(String titular) {
        if (titular == null || titular.isBlank()) {
            System.out.println("Titular inválido.");
            return;
        }
        this.titular = titular.strip();
    }

    public void setNumeroConta(int numeroConta) {
        if (numeroConta <= 0) {
            System.out.println("Número de conta inválido.");
            return;
        }
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (!valorValido(valor) || !Double.isFinite(saldo + valor)) {
            System.out.println("Depósito inválido.");
            return;
        }
        saldo += valor;
    }

    public void sacar(double valor) {
        if (!valorValido(valor) || valor > saldo) {
            System.out.println("Saque inválido ou saldo insuficiente.");
            return;
        }
        saldo -= valor;
    }

    public void transferir(ContaBancaria destino, double valor) {
        if (destino == null || destino == this || !valorValido(valor) || valor > saldo
                || !Double.isFinite(destino.saldo + valor)) {
            System.out.println("Transferência inválida ou saldo insuficiente.");
            return;
        }
        sacar(valor);
        destino.depositar(valor);
    }

    public void exibirDados() {
        System.out.printf(Locale.forLanguageTag("pt-BR"),
                "Titular: %s%nNúmero da conta: %d%nSaldo: R$ %.2f%n", titular, numeroConta, saldo);
    }

    private boolean valorValido(double valor) {
        return Double.isFinite(valor) && valor > 0;
    }
}
