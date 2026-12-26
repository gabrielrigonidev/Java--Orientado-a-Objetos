# Aula 15: Projeto Banco Digital

> **Objetivo:** ver todos os conceitos do curso trabalhando juntos em um sistema pequeno e completo, entender as decisões de design por trás dele e estendê-lo com desafios.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| Aulas 01 a 14 | 2 a 4h | [código do projeto](../exemplos/oop/project/bank) · [testes](../testes/oop/project/bank/BankTest.java) |

---

## 1. O sistema

Um banco que abre contas para clientes, aceita depósitos, saques e transferências, mantém extrato e fecha o mês cobrando tarifa ou pagando rendimento.

**Regras:**

1. Cliente tem nome e CPF (11 dígitos; pontos e traço são ignorados).
2. Conta corrente tem cheque especial: pode sacar até saldo + limite. Paga tarifa mensal de R$ 12,90.
3. Poupança não tem limite. Rende 0,5% ao mês sobre saldo positivo.
4. Todo valor de operação precisa ser positivo.
5. Saque ou transferência acima do disponível é recusado, e nada muda.
6. Transferência é tudo ou nada: ou as duas contas mudam, ou nenhuma.
7. Toda mudança de saldo aparece no extrato.

```bash
java -cp target/classes oop.project.bank.BankApp      # depois de ./mvnw compile
./mvnw test -Dtest='oop/project/**'
```

## 2. Diagrama

```mermaid
classDiagram
    direction LR
    Bank o-- "0..*" Account
    Account --> Customer : titular
    Account *-- "0..*" Transaction : extrato
    Transaction --> TransactionType
    Account <|-- CheckingAccount
    Account <|-- SavingsAccount
    Account ..> InsufficientFundsException : lança
    Bank ..> AccountNotFoundException : lança

    class Bank {
        -Map~String, Account~ accounts
        +openChecking(Customer, BigDecimal) CheckingAccount
        +openSavings(Customer) SavingsAccount
        +get(String) Account
        +transfer(String, String, BigDecimal)
        +monthEnd()
    }
    class Account {
        <<abstract>>
        -BigDecimal balance
        +deposit(BigDecimal)
        +withdraw(BigDecimal)
        +transferTo(Account, BigDecimal)
        +available() BigDecimal
        +monthEnd()*
        #record(TransactionType, BigDecimal, String)
    }
    class Customer {
        <<record>>
        name
        cpf
    }
    class Transaction {
        <<record>>
        type
        amount
        balanceAfter
        description
    }
    class TransactionType {
        <<enumeration>>
    }
```

## 3. Onde está cada conceito

| Aula | Conceito | Onde aparece |
| --- | --- | --- |
| 01-02 | Classes, objetos, construtores, `static` | `Bank` gera números de conta sequenciais; `CheckingAccount.MONTHLY_FEE` |
| 03 | Encapsulamento e invariantes | Saldo `private`, sem setter. Toda mudança passa por `record(...)`, que também grava o extrato. Extrato devolvido com `List.copyOf` |
| 04 | Relacionamentos | `Bank` agrega contas, `Account` é composta pelo extrato e associada ao `Customer` |
| 05 | Herança | `CheckingAccount` e `SavingsAccount` estendem `Account` |
| 06 | Polimorfismo | `Bank.monthEnd()` chama `monthEnd()` de cada conta sem saber o tipo; `available()` sobrescrito na corrente |
| 07 | Classe abstrata e template method | `Account` abstrata; `withdraw` usa `available()`, que cada tipo define |
| 08 | Interfaces e lambdas | `Account::monthEnd` e `Account::getBalance` como method references em `Bank` |
| 09 | Exceções | `InsufficientFundsException` com contexto, `AccountNotFoundException`, `IllegalArgumentException` para valores inválidos |
| 10 | `equals`/`hashCode` | `Customer` (record) igual por valor, usado em `accountsOf` |
| 12 | Coleções, streams, `Optional` | `LinkedHashMap` por número, `find` com `Optional`, `totalBalance` com `reduce` |
| 13 | `enum` e `record` | `TransactionType`, `Customer`, `Transaction` |
| 14 | SRP, Tell don't ask | Conta cuida das próprias regras; o banco só coordena. Ninguém faz `setBalance` |

## 4. Decisões de design para discutir

- **Por que `BigDecimal` e não `double`?** `0.1 + 0.2` em `double` dá `0.30000000000000004`. Para dinheiro, use `BigDecimal` (ou centavos em `long`, como o `Price` da aula 13). Nas aulas anteriores usamos `double` para simplificar.
- **Por que um método único `record(...)` para alterar o saldo?** Garante a regra 7. Se cada operação mexesse em `balance` direto, bastaria esquecer uma linha para o extrato ficar errado. O método é `protected final`: subclasses usam, mas não mudam o comportamento.
- **Por que conferir o saldo antes de mexer em qualquer conta, na transferência?** Para a regra 6. Uma versão ingênua ("deposita no destino e depois tenta sacar da origem") cria dinheiro quando o saque falha.
- **Por que exceções unchecked aqui, se a aula 09 usou checked?** Em aplicações Spring é comum exceção de domínio ser `RuntimeException`, tratada num lugar central que a transforma em resposta HTTP. As duas escolhas são válidas; o importante é ser consistente.
- **Por que `Customer` é record e `Account` é classe?** O cliente é um valor imutável. A conta tem estado que muda (saldo, extrato) e comportamento.

## 5. Desafios de extensão

Cada desafio exercita aulas específicas. Escreva os testes antes ou junto com o código.

| # | Desafio | Aulas |
| --- | --- | --- |
| 1 | `InvestmentAccount`: rende 1% ao mês, mas só permite saque no último dia do mês (receba um `LocalDate` no saque) | 05, 06, 07 |
| 2 | Chaves Pix: o banco mantém `Map<String, Account>` de chaves (CPF, e-mail, telefone) e oferece `pix(key, from, amount)` | 12 |
| 3 | Limite diário de transferência por conta, zerado a cada dia | 03, 09 |
| 4 | Extrato filtrado por tipo e por período (`Transaction` ganha um `LocalDateTime`; receba um `Clock` para testar) | 12, 13 |
| 5 | Tarifas como Strategy: `FeePolicy` com "isento", "fixo" e "por transação"; a conta corrente recebe a política pelo construtor | 08, 14 |
| 6 | `AccountRepository` (interface) com implementação em memória; depois uma com JDBC e `PreparedStatement`, usando try-with-resources | 09, 11, 14 |
| 7 | Menu de console com `Scanner` para operar o banco | 01 a 09 |

## 6. Outros projetos para praticar

Sem testes prontos. Modele as classes primeiro (desenhe o diagrama), depois implemente.

- **Escola:** turmas com alunos e disciplinas; média por aluno, alunos aprovados por turma, disciplina com maior média.
- **Restaurante:** pedidos com itens (composição), status do pedido em `enum`, conta com taxa de serviço opcional, divisão da conta entre pessoas.
- **Centro de treinamentos:** treinamentos online (link) e presenciais (sala) como subclasses ou `sealed`; instrutor disponível ou não; alunos acumulam horas por treinamento concluído.
- **Biblioteca com multas:** empréstimo com data de devolução; multa por dia de atraso; limite de livros por leitor.
- **Estoque com fornecedores:** produtos por fornecedor, pedido de reposição automático quando o estoque fica abaixo do mínimo.

## 7. Roteiro para o professor

| Tempo | Atividade |
| --- | --- |
| 20 min | Rodar `BankApp` e ler a saída com a turma. Apresentar as regras. |
| 30 min | Percorrer o código com a tabela da seção 3: para cada aula, achar o conceito no projeto. |
| 20 min | Discutir as decisões da seção 4, principalmente `BigDecimal` e a transferência tudo ou nada. |
| 60+ min | Turma escolhe um ou dois desafios da seção 5, em duplas. |
| 10 min | Apresentação rápida das soluções. |

---

[← Aula 14](14-principios-de-design.md) · [Início](../README.md)
