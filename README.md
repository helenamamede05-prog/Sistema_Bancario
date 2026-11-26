# Sistema Bancário

Abra esta pasta no IntelliJ IDEA e execute **Executar** ou o método main de `test.ContaBancariaTest01`. Use JDK 17 ou superior.

O exemplo abre as contas de Rafael e Ana, executa depósitos e saques, verifica as rejeições e demonstra a transferência de R$ 150,00.

O campo privado `saldo` só pode ser acessado diretamente dentro da classe. O exemplo de acesso direto está comentado na classe de teste porque causa erro de compilação. A ausência de setter garante que as alterações ocorram pelos métodos que validam valores e saldo disponível.
