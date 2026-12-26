# Aula 09: Exceções

> **Objetivo:** entender a hierarquia de exceções, diferenciar checked de unchecked, lançar, tratar e repassar erros, criar exceções próprias com contexto e fechar recursos com try-with-resources.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 08](08-interfaces.md) | 2h | [exemplos](../exemplos/oop/m09_exceptions) · [exercícios](../exercicios/oop/m09_exceptions/exercise) · [testes](../testes/oop/m09_exceptions/exercise) |

---

## 1. A ideia central

Desde a aula 03, usamos `throw new IllegalArgumentException(...)` para recusar argumentos inválidos. Exceção é o jeito do Java dizer "não deu para fazer o que você pediu, e aqui está o motivo". Ela **interrompe** o fluxo normal e sobe pela pilha de chamadas até alguém tratá-la. Se ninguém tratar, o programa para e imprime o *stack trace*.

Exceção também é objeto: tem classe, herança, atributos e métodos. Por isso ela está num curso de POO.

## 2. Conceitos

### Hierarquia

```mermaid
classDiagram
    Throwable <|-- Error
    Throwable <|-- Exception
    Exception <|-- RuntimeException
    Exception <|-- IOException
    Exception <|-- SQLException
    RuntimeException <|-- IllegalArgumentException
    RuntimeException <|-- IllegalStateException
    RuntimeException <|-- NullPointerException
    IllegalArgumentException <|-- NumberFormatException
```

| Tipo | Exemplo | O compilador obriga a tratar? | Quando |
| --- | --- | --- | --- |
| `Error` | `OutOfMemoryError` | não | problema da JVM. Não trate |
| **checked** (`Exception`, fora de `RuntimeException`) | `IOException`, `SQLException` | **sim** | falhas esperadas e recuperáveis: arquivo sumiu, banco caiu |
| **unchecked** (`RuntimeException`) | `IllegalArgumentException`, `NullPointerException` | não | bug ou entrada inválida |

### `throw`, `throws`, `try`/`catch`/`finally`

```java
static void count(int start, int end) throws InvalidRangeException { // throws: avisa na assinatura
    if (start > end) {
        throw new InvalidRangeException(start, end);                  // throw: lança
    }
    ...
}

try {
    count(10, 3);
} catch (InvalidRangeException e) {      // trata
    System.out.println("Erro: " + e.getMessage());
} finally {                              // roda sempre, com ou sem exceção
    System.out.println("fim");
}
```

- `catch` mais específico vem antes do mais genérico.
- **Multi-catch:** `catch (NullPointerException | ClassCastException e)`.
- Para uma exceção checked, você tem duas opções: tratar com `try/catch` ou repassar com `throws`.

### try-with-resources

```java
try (Connection conn = DriverManager.getConnection(url);
     PreparedStatement stmt = conn.prepareStatement(sql)) {
    ...
}   // stmt e conn são fechados aqui, mesmo se der exceção
```

Funciona com qualquer `AutoCloseable` e fecha na ordem inversa da abertura. É o jeito certo de lidar com conexões JDBC, arquivos e streams. Rode [`ResourcesDemo`](../exemplos/oop/m09_exceptions/ResourcesDemo.java).

### Exceções próprias

```java
public class InsufficientFundsException extends Exception {
    private final double available;
    private final double requested;

    public InsufficientFundsException(double available, double requested) {
        super("Saldo insuficiente: disponível R$ ..., pedido R$ ...");
        this.available = available;
        this.requested = requested;
    }
}
```

- Nome que diz o problema, terminando em `Exception`.
- **Sempre com mensagem**, e com os dados que ajudam a entender o erro.
- Estenda `Exception` (checked) ou `RuntimeException` (unchecked) conforme a regra da tabela acima.

### Encadeamento (causa)

```java
try {
    return Integer.parseInt(text);
} catch (NumberFormatException e) {
    throw new InvalidAgeException("Idade inválida: " + text, e);   // e vira a causa
}
```

Ao trocar uma exceção técnica por uma do seu domínio, passe a original como causa. O stack trace mostra as duas e nada se perde.

### Checked ou unchecked para minhas exceções?

Não existe consenso. Uma regra prática:

- **Argumento inválido, estado impossível, bug:** unchecked (`IllegalArgumentException`, `IllegalStateException`).
- **Situação de negócio que quem chama precisa decidir como tratar** (saldo insuficiente, item fora de estoque): checked deixa isso explícito na assinatura. Muitos projetos com Spring preferem unchecked para tudo e tratam no `@ControllerAdvice`. O importante é a equipe combinar e manter o padrão.

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`InvalidRangeException.java`](../exemplos/oop/m09_exceptions/InvalidRangeException.java) + [`CountdownDemo.java`](../exemplos/oop/m09_exceptions/CountdownDemo.java) | Exceção checked própria com contexto, `throw`, `throws`, `try/catch` |
| [`ResourcesDemo.java`](../exemplos/oop/m09_exceptions/ResourcesDemo.java) | try-with-resources com dois recursos, ordem de fechamento, `finally` |
| [`CheckedVsUncheckedDemo.java`](../exemplos/oop/m09_exceptions/CheckedVsUncheckedDemo.java) | `NumberFormatException`, `IOException` obrigatória, multi-catch, causa |
| [`SwallowedExceptionDemo.java`](../exemplos/oop/m09_exceptions/SwallowedExceptionDemo.java) | O erro de engolir a exceção e devolver `null` |

## 4. Erros comuns

- **Engolir a exceção:** `catch (SQLException e) { System.err.println(e.getMessage()); return null; }`. O erro reaparece depois como `NullPointerException`, longe da causa.
- **`catch (Exception e)` genérico** que esconde bugs junto com o erro esperado.
- **Exceção sem mensagem**, como `class InvalidParametersException extends Exception {}`. Quem lê o log não sabe o que aconteceu.
- **Usar exceção para controle de fluxo normal**, como sair de um laço lançando exceção.
- **Perder a causa** ao trocar de exceção: `throw new MyException("erro")` dentro de um `catch` sem passar `e`.
- **`finally` com `return`**: engole qualquer exceção do `try`.
- **Fechar recurso na mão** e esquecer quando dá erro. Use try-with-resources.

## 5. Exercícios

| # | Classes | O que fazer |
| --- | --- | --- |
| 9.1 | [`InsufficientFundsException`](../exercicios/oop/m09_exceptions/exercise/InsufficientFundsException.java), [`Wallet`](../exercicios/oop/m09_exceptions/exercise/Wallet.java), [`TransferService`](../exercicios/oop/m09_exceptions/exercise/TransferService.java) | Exceção checked com contexto, saque que lança sem alterar saldo, transferência que não deposita se o saque falhar |
| 9.2 | [`AgeParser`](../exercicios/oop/m09_exceptions/exercise/AgeParser.java) | Converter texto em idade, encadeando `NumberFormatException` como causa |

```bash
./mvnw test -Dtest='oop/m09_exceptions/**'
```

Repare como os testes usam `assertThrows`: ele roda o código, confere o tipo da exceção e devolve o objeto para você inspecionar mensagem e causa.

**Desafio extra (sem teste):** refaça o `BankAccount` da aula 03 trocando o `boolean` de `withdraw` por `InsufficientFundsException`. Compare as duas versões de quem chama.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Qual a diferença entre <code>throw</code> e <code>throws</code>?</summary>

`throw` lança uma exceção agora. `throws` na assinatura avisa que o método pode lançar aquela exceção (obrigatório para checked não tratadas).
</details>

<details>
<summary>2. Por que <code>Files.readString(...)</code> sem try/catch não compila, mas <code>Integer.parseInt("x")</code> compila?</summary>

`readString` declara `IOException`, que é checked. `parseInt` lança `NumberFormatException`, que é unchecked (`RuntimeException`).
</details>

<details>
<summary>3. Em <code>TransferService</code>, por que a ordem "saca, depois deposita" importa?</summary>

Se o saque lançar exceção, o depósito nunca roda e ninguém muda. Na ordem inversa, o destino receberia o dinheiro e o saque falharia depois, criando dinheiro do nada.
</details>

<details>
<summary>4. O que se ganha passando a exceção original como causa?</summary>

O stack trace mostra a cadeia completa: a exceção do domínio ("Idade inválida") e o erro técnico que a gerou. Fica fácil achar o problema.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 10 min | Rodar um programa que lança `NullPointerException` e ler o stack trace com a turma. |
| 20 min | Hierarquia, checked x unchecked com `CheckedVsUncheckedDemo`. |
| 15 min | `throw`, `throws`, exceção própria com `CountdownDemo`. |
| 10 min | try-with-resources com `ResourcesDemo`. |
| 10 min | `SwallowedExceptionDemo`: por que nunca "imprimir e devolver null". |
| 45 min | Exercícios 9.1 e 9.2. |
| 10 min | Perguntas da seção 6. |

## Resumo

- Exceção interrompe o fluxo e sobe até alguém tratar.
- Checked: o compilador obriga a tratar ou declarar. Unchecked: bugs e entradas inválidas.
- Exceções próprias têm nome claro, mensagem e dados de contexto.
- Passe a causa ao trocar de exceção. Nunca engula exceção. Feche recursos com try-with-resources.

---

[← Aula 08](08-interfaces.md) · [Início](../README.md) · Próxima: [Aula 10: equals, hashCode e Comparable →](10-equals-hashcode-comparable.md)
