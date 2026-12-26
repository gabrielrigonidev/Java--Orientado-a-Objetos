# Aula 03: Encapsulamento

> **Objetivo:** proteger o estado de um objeto para que ele nunca fique inválido, usar os modificadores de acesso, decidir quais getters e setters criar e evitar que listas internas vazem.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 02](02-construtores-e-static.md) | 2h | [exemplos](../exemplos/oop/m03_encapsulation) · [exercícios](../exercicios/oop/m03_encapsulation/exercise) · [testes](../testes/oop/m03_encapsulation/exercise) |

---

## 1. A ideia central

Um caixa eletrônico não deixa você abrir a gaveta e pegar o dinheiro. Você pede um saque, e a máquina confere o saldo antes de liberar. Encapsular é isso: **esconder o estado e expor só operações que respeitam as regras**.

Nas aulas 01 e 02, qualquer código podia escrever `account.balance = -1000`. Com encapsulamento, essa linha nem compila.

## 2. Conceitos

### Modificadores de acesso

| Modificador | UML | Quem enxerga |
| --- | --- | --- |
| `public` | `+` | qualquer classe |
| `protected` | `#` | mesmo pacote + subclasses (aula 05) |
| *(nenhum)* "package-private" | `~` | só classes do mesmo pacote |
| `private` | `-` | só a própria classe |

Valem para atributos, métodos, construtores e (`public` ou package-private) para classes.

**Regra prática:** atributos `private` sempre. Métodos `public` só quando fazem parte do que a classe oferece. O resto fica `private`.

### Invariantes

Invariante é uma regra que **precisa valer o tempo todo**: "saldo nunca negativo", "turma com no máximo 30 alunos". Se o atributo é `private` e todo método que o altera confere a regra, ela vale sempre, não importa quem use a classe.

```java
public boolean withdraw(double amount) {
    if (amount <= 0) {
        throw new IllegalArgumentException("Saque precisa ser positivo: " + amount);
    }
    if (amount > balance) {
        return false;            // regra de negócio: recusa sem quebrar nada
    }
    balance -= amount;
    return true;
}
```

`throw new IllegalArgumentException(...)` interrompe o método e avisa que o argumento é inválido. Exceções são a aula 09; por enquanto, use para recusar entradas que não fazem sentido.

### Getters e setters não são automáticos

Gerar getter e setter para todo atributo pela IDE devolve o problema: `setBalance(-1000)` é o mesmo que `balance = -1000`.

| Pergunta | Se a resposta é "não" |
| --- | --- |
| Quem está fora precisa **ler** este dado? | sem getter |
| Quem está fora precisa **trocar** este dado livremente? | sem setter. Crie um método com intenção: `deposit()`, `rename()` |
| O dado muda depois de criado? | marque `final` |

### `final` e imutabilidade

`private final String number;` precisa ser definido no construtor e nunca mais muda. Uma classe com todos os atributos `final` e sem setters é **imutável**, como `String`. Objetos imutáveis são mais fáceis de entender e seguros para compartilhar.

### Coleções: o vazamento pelo getter

```java
private final List<String> students = new ArrayList<>();

public List<String> getStudents() {
    return students;            // ERRADO: quem chamar pode dar add() e furar a regra
}

public List<String> getStudents() {
    return List.copyOf(students); // CERTO: cópia que não aceita alterações
}
```

`private` protege a variável, não o objeto que ela aponta. Se você entrega a referência da lista, entrega a lista.

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`BankAccountUnsafe.java`](../exemplos/oop/m03_encapsulation/BankAccountUnsafe.java) | Antes: atributos `public`, saque sem conferir saldo |
| [`BankAccount.java`](../exemplos/oop/m03_encapsulation/BankAccount.java) | Depois: `private`, `final`, validação e getters só do necessário |
| [`Classroom.java`](../exemplos/oop/m03_encapsulation/Classroom.java) | Getter que vaza a lista x getter com `List.copyOf` |
| [`EncapsulationDemo.java`](../exemplos/oop/m03_encapsulation/EncapsulationDemo.java) | Os três casos rodando lado a lado |
| [`visibility/`](../exemplos/oop/m03_encapsulation/visibility) + [`OtherPackageDemo.java`](../exemplos/oop/m03_encapsulation/OtherPackageDemo.java) | Os quatro modificadores vistos do mesmo pacote e de outro pacote |

## 4. Erros comuns

- **Getter e setter para tudo.** Vira um atributo público com mais passos.
- **Getter que não devolve nada.** `public void getBalance()` que só imprime o saldo não é getter. Getter devolve o valor; quem chama decide se imprime.
- **Validar no `main` em vez de na classe.** Se a regra está fora, o próximo programador que usar a classe não sabe dela.
- **Devolver a lista interna** no getter.
- **Lançar exceção para regra de negócio comum** quando um `boolean` basta (ou o contrário: devolver `false` para um argumento absurdo como depósito negativo). Combine com a turma um critério: *argumento inválido → exceção; operação recusada pelas regras → resultado*.

## 5. Exercícios

| # | Classe | O que fazer |
| --- | --- | --- |
| 3.1 | [`BankAccount`](../exercicios/oop/m03_encapsulation/exercise/BankAccount.java) | Conta com cheque especial: validações, saque até saldo + limite, sem `setBalance` |
| 3.2 | [`Playlist`](../exercicios/oop/m03_encapsulation/exercise/Playlist.java) | Lista de músicas que não vaza pelo getter |

```bash
./mvnw test -Dtest='oop/m03_encapsulation/**'
```

O `BankAccountTest` confere por reflexão se todos os atributos são `private` e se não existe `setBalance`. Não adianta "passar no teste" abrindo o estado.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Se <code>balance</code> é private, mas existe <code>setBalance(double)</code> sem validação, a classe está encapsulada?</summary>

Não. O estado continua podendo ficar inválido. Encapsular é proteger as regras, não só esconder o nome do atributo.
</details>

<details>
<summary>2. Qual a diferença entre <code>private</code> e package-private?</summary>

`private` só a própria classe enxerga. Package-private (sem modificador) qualquer classe do mesmo pacote enxerga.
</details>

<details>
<summary>3. <code>private final List&lt;String&gt; items</code> impede alguém de adicionar itens?</summary>

Não. `final` impede trocar a lista por outra; `add()` continua funcionando. Para proteger o conteúdo, não entregue a referência (`List.copyOf`).
</details>

<details>
<summary>4. Por que <code>requirePositive</code> da solução é <code>private</code>?</summary>

É um detalhe interno usado pelos métodos públicos. Se fosse `public`, viraria parte do contrato da classe e ninguém poderia mudá-lo sem quebrar quem usa.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 10 min | Mostrar `BankAccountUnsafe` e pedir para a turma "roubar o banco" em uma linha. |
| 20 min | Modificadores com `visibility/` e `OtherPackageDemo`: descomentar linhas e ver o erro de compilação. |
| 25 min | Refatorar ao vivo a conta insegura até chegar no `BankAccount`. Discutir quais getters criar. |
| 10 min | Vazamento de lista com `Classroom`. |
| 45 min | Exercícios 3.1 e 3.2. |
| 10 min | Perguntas da seção 6. |

## Resumo

- Atributos `private`; o estado só muda por métodos que conferem as regras.
- Invariantes valem sempre porque não existe caminho que as quebre.
- Getter só do necessário, setter quase nunca, `final` no que não muda.
- Não devolva coleções internas: devolva cópia imutável.

---

[← Aula 02](02-construtores-e-static.md) · [Início](../README.md) · Próxima: [Aula 04: Relacionamentos entre objetos →](04-relacionamentos-entre-objetos.md)
