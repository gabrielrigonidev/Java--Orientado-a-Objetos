# Aula 02: Construtores, sobrecarga e `static`

> **Objetivo:** criar objetos já em um estado válido com construtores, reaproveitar código com `this(...)`, entender sobrecarga e saber quando algo pertence à classe (`static`) e não a cada objeto.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 01](01-classes-e-objetos.md) | 2h | [exemplos](../exemplos/oop/m02_constructors_static) · [exercícios](../exercicios/oop/m02_constructors_static/exercise) · [testes](../testes/oop/m02_constructors_static/exercise) |

---

## 1. A ideia central

Na aula 01, criamos o objeto e depois preenchemos os atributos um por um. Isso deixa o objeto "meio pronto" por um tempo, e nada impede alguém de esquecer um campo. O **construtor** resolve: ele roda no momento do `new` e garante que o objeto nasce completo.

## 2. Conceitos

### Construtor

```java
public class Product {
    String name;
    double price;

    Product(String name, double price) {  // mesmo nome da classe, sem tipo de retorno
        this.name = name;                 // this.name = atributo, name = parâmetro
        this.price = price;
    }
}

Product p = new Product("Caderno", 25.0);
```

- Tem o **mesmo nome da classe** e **não tem tipo de retorno** (nem `void`).
- Se você não escreve nenhum, o Java cria um **construtor padrão** vazio, sem parâmetros.
- Se você escreve qualquer construtor, o padrão **some**. `new Product()` passa a não compilar.

### Sobrecarga (overloading)

Vários construtores ou métodos com **o mesmo nome e parâmetros diferentes** (quantidade, tipo ou ordem). O compilador escolhe pela chamada.

```java
void applyDiscount(double percent) { ... }
void applyDiscount(double percent, double maxDiscount) { ... }
```

O tipo de retorno **não** diferencia sobrecarga. `int total()` e `double total()` juntos não compilam.

### Encadeamento com `this(...)`

Um construtor pode chamar outro da mesma classe. Assim a lógica de inicialização fica num lugar só.

```java
Product(String name)               { this(name, 0.0); }
Product(String name, double price) { this(name, price, DEFAULT_QUANTITY); }
Product(String name, double price, int quantity) {
    this.name = name;
    this.price = price;
    this.quantity = quantity;
}
```

`this(...)` precisa ser a **primeira instrução** do construtor.

### `static`: da classe, não do objeto

| | De instância | `static` |
| --- | --- | --- |
| Pertence a | cada objeto | à classe |
| Quantas cópias | uma por objeto | uma só, compartilhada |
| Como acessar | `product.price` | `Product.createdCount` |
| Enxerga atributos de instância? | sim | **não** (de qual objeto seriam?) |

Usos típicos:

- **Constantes:** `static final int MAX_SPEED = 180;` (nome em MAIÚSCULAS).
- **Contadores e geradores de id** compartilhados entre todos os objetos.
- **Métodos utilitários** que não dependem de estado: `Math.max(a, b)`, `Integer.parseInt("42")`.
- **Fábricas** (*static factory methods*): `Temperature.ofFahrenheit(98.6)`.

### Por que fábricas static?

Dois construtores `Temperature(double celsius)` e `Temperature(double fahrenheit)` têm a mesma assinatura e não compilam. Fábricas com nomes diferentes resolvem e deixam a intenção clara:

```java
Temperature.ofCelsius(25);
Temperature.ofFahrenheit(98.6);
```

O mesmo padrão aparece na biblioteca do Java: `List.of(...)`, `LocalDate.of(2026, 1, 15)`, `Optional.empty()`.

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`Product.java`](../exemplos/oop/m02_constructors_static/Product.java) | Três construtores encadeados, sobrecarga de método, contador e constante `static` |
| [`Temperature.java`](../exemplos/oop/m02_constructors_static/Temperature.java) | Construtor `private` + fábricas `static` com nomes |
| [`ConstructorsDemo.java`](../exemplos/oop/m02_constructors_static/ConstructorsDemo.java) | Tudo em uso |

## 4. Erros comuns

- **`this.name = name` esquecido:** escrever `name = name` atribui o parâmetro a ele mesmo e o atributo fica `null`.
- **Colocar tipo de retorno no construtor:** `void Product(...)` vira um método comum com o nome da classe, e o construtor que você queria não existe.
- **Copiar e colar a inicialização** em todos os construtores em vez de usar `this(...)`. Na primeira mudança, um deles fica para trás.
- **Usar `static` para "facilitar o acesso".** Atributo `static` é um só para o programa inteiro. Se `balance` fosse `static`, todas as contas teriam o mesmo saldo.
- **Tentar usar atributo de instância dentro de método `static`:** erro de compilação *non-static variable cannot be referenced from a static context*. É o caso clássico de quem escreve tudo dentro do `main`.

## 5. Exercícios

| # | Classe | O que fazer |
| --- | --- | --- |
| 2.1 | [`Car`](../exercicios/oop/m02_constructors_static/exercise/Car.java) | Construtor, ligar/desligar, acelerar até `MAX_SPEED`, frear até 0 |
| 2.2 | [`Ticket`](../exercicios/oop/m02_constructors_static/exercise/Ticket.java) | Ids sequenciais com contador `static`, dois construtores encadeados, sobrecarga `finalPrice()` / `finalPrice(boolean)` |

```bash
./mvnw test -Dtest='oop/m02_constructors_static/**'
```

Repare no [`TicketTest`](../testes/oop/m02_constructors_static/exercise/TicketTest.java): ele nunca verifica "id igual a 1", só "o segundo é o primeiro + 1". Estado `static` sobrevive entre testes. Vale discutir isso com a turma.

**Desafio extra (sem teste):** crie `Money` com construtor `private` e as fábricas `Money.ofReais(double)` e `Money.ofCents(long)`.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Uma classe tem só o construtor <code>Product(String name)</code>. <code>new Product()</code> compila?</summary>

Não. Ao declarar um construtor, o padrão sem parâmetros deixa de ser criado.
</details>

<details>
<summary>2. <code>int total()</code> e <code>double total()</code> podem existir na mesma classe?</summary>

Não. Sobrecarga depende só dos parâmetros. O tipo de retorno não conta.
</details>

<details>
<summary>3. Por que um método <code>static</code> não consegue ler <code>this.price</code>?</summary>

Porque ele é chamado pela classe, sem objeto. Não existe `this` nem um `price` específico.
</details>

<details>
<summary>4. Quando faz sentido um construtor <code>private</code>?</summary>

Quando você quer obrigar o uso de fábricas `static` (nomes mais claros, validação, cache) ou impedir instâncias, como em classes só com métodos utilitários.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 10 min | Revisão: criar um `Product` da aula 01 campo a campo e perguntar "o que acontece se eu esquecer o preço?" |
| 25 min | Construtor, sumiço do construtor padrão e `this.name = name` (mostrar o bug do `name = name`). |
| 20 min | Sobrecarga e `this(...)` no `Product`. Rodar `ConstructorsDemo`. |
| 15 min | `static`: desenhar a classe com um contador e três objetos apontando para ele. Fábricas do `Temperature`. |
| 40 min | Exercícios 2.1 e 2.2. |
| 10 min | Perguntas da seção 6. |

## Resumo

- Construtor garante que o objeto nasce válido. Sem construtor declarado, existe o padrão vazio.
- Sobrecarga: mesmo nome, parâmetros diferentes. `this(...)` encadeia construtores.
- `static` pertence à classe: constantes, contadores, utilitários e fábricas.
- Método `static` não enxerga atributos de instância.

---

[← Aula 01](01-classes-e-objetos.md) · [Início](../README.md) · Próxima: [Aula 03: Encapsulamento →](03-encapsulamento.md)
