package test;

import dominio.ContaBancaria;

public class ContaBancariaTest01 {
    public static void main(String[] args) {
        ContaBancaria rafael = cadastrar("Rafael", 1001);
        ContaBancaria ana = cadastrar("Ana", 1002);
        rafael.depositar(1000);
        rafael.sacar(350);
        ana.depositar(500);

        System.out.println("========== CONTA 01 ==========");
        rafael.exibirDados();
        System.out.println("\n========== CONTA 02 ==========");
        ana.exibirDados();

        rafael.depositar(-100);
        rafael.sacar(5000);
        ana.depositar(0);
        ana.sacar(-50);
        rafael.depositar(Double.NaN);
        ana.sacar(Double.POSITIVE_INFINITY);
        rafael.setTitular(" ");
        ana.setNumeroConta(0);
        verificar(rafael.getSaldo() == 650 && ana.getSaldo() == 500, "Operações inválidas");
        verificar(rafael.getTitular().equals("Rafael") && ana.getNumeroConta() == 1002,
                "Dados inválidos");

        // rafael.saldo = 999999;  // Erro de compilação: saldo é private.
        rafael.transferir(null, 150);
        rafael.transferir(ana, 1000);
        verificar(rafael.getSaldo() == 650 && ana.getSaldo() == 500, "Transferências inválidas");
        rafael.transferir(ana, 150);
        verificar(rafael.getSaldo() == 500 && ana.getSaldo() == 650, "Transferência válida");
        System.out.println("\n========== APÓS TRANSFERÊNCIA ==========");
        rafael.exibirDados();
        ana.exibirDados();
    }

    private static ContaBancaria cadastrar(String titular, int numero) {
        ContaBancaria conta = new ContaBancaria();
        conta.setTitular(titular);
        conta.setNumeroConta(numero);
        return conta;
    }

    private static void verificar(boolean condicao, String cenario) {
        if (!condicao) {
            throw new AssertionError(cenario);
        }
    }
}
