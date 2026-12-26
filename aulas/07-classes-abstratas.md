# Aula 07: Classes abstratas

> **Objetivo:** modelar conceitos que não devem ser instanciados sozinhos, obrigar subclasses a implementar partes específicas com métodos abstratos e reaproveitar o resto com o padrão *Template Method*.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 06](06-polimorfismo.md) | 2h | [exemplos](../exemplos/oop/m07_abstract_classes) · [exercícios](../exercicios/oop/m07_abstract_classes/exercise) · [testes](../testes/oop/m07_abstract_classes/exercise) |

---

## 1. A ideia central

Na aula 06, `Content` era uma classe comum. Nada impedia `new Content("???")`, um conteúdo que não é curso nem mentoria e vale um XP inventado. Algumas classes existem **só para serem estendidas**: "uma conta", "uma forma geométrica". Ninguém abre "uma conta" no banco; abre uma corrente ou uma poupança.

Classe abstrata é isso: um molde **incompleto de propósito**, que junta o que é comum e deixa buracos que cada subclasse precisa preencher.

## 2. Conceitos

### `abstract class` e `abstract` method

```java
public abstract class Account {
    private double balance;                 // pode ter estado

    protected Account(String owner) { ... } // pode ter construtor

    public abstract void monthEnd();        // sem corpo: a subclasse É OBRIGADA a implementar

    public void deposit(double amount) { ... } // pode ter métodos concretos
}
```

| Regra | |
| --- | --- |
| `new Account(...)` | **não compila** |
| Classe com método abstrato | precisa ser `abstract` |
| Subclasse concreta | precisa implementar **todos** os métodos abstratos, ou também ser `abstract` |
| Construtor | existe e roda via `super(...)`. Costuma ser `protected` |
| Variável do tipo abstrato | permitida e muito usada: `Account a = new SavingsAccount(...)` |

### Template Method

A classe abstrata define o **esqueleto** de um algoritmo e deixa um ou mais passos para as subclasses:

```java
// Na classe abstrata: o formato é fixo
@Override
public String toString() {
    return String.format("%s #%d | %s | saldo R$ %.2f", type(), number, owner, balance);
}

protected abstract String type();   // o pedaço que varia
```

O mesmo vale para `describe()` do exercício: igual para todas as formas, usando `area()` e `perimeter()` de cada uma.

### Dando acesso controlado às subclasses

`balance` continua `private`. As subclasses precisam mexer nele no fechamento do mês, então `Account` oferece um método `protected`:

```java
protected void adjustBalance(double delta) { balance += delta; }
```

Assim só subclasses ajustam o saldo, e o resto do programa continua sem setter.

### Classe abstrata x interface (prévia da aula 08)

| | Classe abstrata | Interface |
| --- | --- | --- |
| Estado (atributos de instância) | sim | não |
| Construtor | sim | não |
| Quantas uma classe pode estender/implementar | uma | várias |
| Relação | "é um" com implementação compartilhada | "sabe fazer" (contrato) |

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`Account.java`](../exemplos/oop/m07_abstract_classes/Account.java) | Estado, construtor `protected`, métodos concretos, métodos abstratos, `adjustBalance` protegido, `toString` como template method |
| [`CheckingAccount.java`](../exemplos/oop/m07_abstract_classes/CheckingAccount.java) | Fechamento do mês com tarifa |
| [`SavingsAccount.java`](../exemplos/oop/m07_abstract_classes/SavingsAccount.java) | Fechamento do mês com juros |
| [`AbstractDemo.java`](../exemplos/oop/m07_abstract_classes/AbstractDemo.java) | `new Account` não compila; lista de `Account` fechando o mês polimorficamente |

```mermaid
classDiagram
    Account <|-- CheckingAccount
    Account <|-- SavingsAccount
    class Account {
        <<abstract>>
        -int number
        -String owner
        -double balance
        +deposit(double)
        +withdraw(double) boolean
        +transferTo(Account, double) boolean
        +monthEnd()* 
        #type()* String
        #adjustBalance(double)
    }
    class CheckingAccount {
        +monthEnd()
        #type() String
    }
    class SavingsAccount {
        +monthEnd()
        #type() String
    }
```

Em UML, método abstrato aparece em itálico ou com `*`; a classe, com `<<abstract>>`.

## 4. Erros comuns

- **Subclasses que não acrescentam nada.** Se `CheckingAccount` e `SavingsAccount` só repassam o construtor, a hierarquia não tem motivo. Aqui cada uma fecha o mês de um jeito.
- **Transferência que deposita mesmo quando o saque falhou.** `transferTo` precisa checar o resultado de `withdraw` antes de depositar.
- **Ignorar o pedido em silêncio.** Um `withdraw` que só não faz nada quando falta saldo esconde o problema de quem chamou. Devolva `boolean` ou lance exceção.
- **Tornar abstrato algo que tem uma implementação padrão razoável.** Método abstrato obriga todas as subclasses a escrever código. Se a maioria faria igual, deixe concreto e sobrescreva onde precisar.
- **Usar classe abstrata só para compartilhar constantes.** Isso é trabalho de uma classe utilitária ou de um `enum` (aula 13).

## 5. Exercícios

| # | Classes | O que fazer |
| --- | --- | --- |
| 7.1 | [`Shape`](../exercicios/oop/m07_abstract_classes/exercise/Shape.java) (abstrata) → [`Circle`](../exercicios/oop/m07_abstract_classes/exercise/Circle.java), [`Rectangle`](../exercicios/oop/m07_abstract_classes/exercise/Rectangle.java), [`Triangle`](../exercicios/oop/m07_abstract_classes/exercise/Triangle.java) + [`Shapes`](../exercicios/oop/m07_abstract_classes/exercise/Shapes.java) | Área e perímetro de cada forma, `describe()` como template method, soma de áreas e maior forma |

```bash
./mvnw test -Dtest='oop/m07_abstract_classes/**'
```

O último teste cria um "Quadrado" com uma **classe anônima** (`new Shape("Quadrado") { ... }`), uma subclasse criada ali mesmo. Se `describe()` e `Shapes` funcionarem com ela, o template method está certo.

**Desafio extra (sem teste):** transforme o `Content` da aula 06 em classe abstrata, com `xp()` abstrato. O que muda em `Developer`? (Resposta: nada.)

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Uma classe abstrata pode ter construtor, se ninguém pode dar <code>new</code> nela?</summary>

Pode e costuma ter. Ele roda quando uma subclasse é criada, pelo `super(...)`, e inicializa a parte comum do objeto.
</details>

<details>
<summary>2. O que acontece se <code>CheckingAccount</code> não implementar <code>monthEnd()</code>?</summary>

Não compila, a menos que `CheckingAccount` também seja declarada `abstract`.
</details>

<details>
<summary>3. Por que <code>adjustBalance</code> é <code>protected</code> e não <code>public</code>?</summary>

Para que só as subclasses possam ajustar o saldo diretamente (tarifa, juros). O resto do programa continua obrigado a usar `deposit` e `withdraw`, que validam.
</details>

<details>
<summary>4. O que é Template Method?</summary>

Um método na superclasse que define a sequência fixa de passos e chama métodos (geralmente abstratos) que as subclasses implementam. Ex.: `describe()` usando `area()` e `perimeter()`.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 10 min | Mostrar `new Content("???")` da aula 06 e perguntar se aquilo deveria existir. |
| 25 min | `Account` abstrata ao vivo: estado, construtor `protected`, `monthEnd()` abstrato, `adjustBalance`. |
| 15 min | Template method no `toString`. Tabela classe abstrata x interface. |
| 55 min | Exercício 7.1. Mostrar a classe anônima do teste. |
| 15 min | Perguntas da seção 6 e desafio extra. |

## Resumo

- Classe abstrata não pode ser instanciada; existe para ser estendida.
- Pode ter estado, construtor e métodos concretos, além dos abstratos.
- Método abstrato obriga cada subclasse concreta a implementá-lo.
- Template method: o esqueleto fica na superclasse; os passos que variam, nas subclasses.

---

[← Aula 06](06-polimorfismo.md) · [Início](../README.md) · Próxima: [Aula 08: Interfaces →](08-interfaces.md)
