# Sistema Bancário

## Código Java

[Abrir a classe principal](https://github.com/helenamamede05-prog/Sistema_Bancario/blob/main/src/test/ContaBancariaTest01.java)

### Classes do projeto

| Arquivo |
| --- |
| [ContaBancaria.java](https://github.com/helenamamede05-prog/Sistema_Bancario/blob/main/src/dominio/ContaBancaria.java) |

### Programas e testes

| Arquivo |
| --- |
| [ContaBancariaTest01.java](https://github.com/helenamamede05-prog/Sistema_Bancario/blob/main/src/test/ContaBancariaTest01.java) |

## Como executar

Abra o repositório no IntelliJ IDEA, marque `src` como pasta de código-fonte, selecione o JDK 17 ou superior e execute o `main` de [ContaBancariaTest01.java](https://github.com/helenamamede05-prog/Sistema_Bancario/blob/main/src/test/ContaBancariaTest01.java).

O exemplo abre as contas de Rafael e Ana, executa depósitos e saques, verifica as rejeições e demonstra a transferência de R$ 150,00.

O campo privado `saldo` só pode ser acessado diretamente dentro da classe. O exemplo de acesso direto está comentado na classe de teste porque causa erro de compilação. A ausência de setter garante que as alterações ocorram pelos métodos que validam valores e saldo disponível.
