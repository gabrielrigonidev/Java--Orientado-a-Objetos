# Aula 11: Generics

> **Objetivo:** escrever classes e métodos que funcionam para vários tipos sem perder a segurança de tipo, usar tipos limitados (`extends`), curingas (`?`) e entender por que o Java às vezes pede um `Class<T>`.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 10](10-equals-hashcode-comparable.md) | 2h | [exemplos](../exemplos/oop/m11_generics) · [exercícios](../exercicios/oop/m11_generics/exercise) · [testes](../testes/oop/m11_generics/exercise) |

---

## 1. A ideia central

Uma pilha de pratos e uma pilha de livros funcionam igual: empilha, desempilha, olha o topo. Escrever `PlateStack`, `BookStack`, `StringStack` é repetição. Usar `Object` para tudo perde a segurança: cabe qualquer coisa e você descobre o erro no cast, em produção.

Generics deixam você escrever **uma** `GenericStack<T>` e, na hora de usar, dizer o tipo: `GenericStack<String>`. O compilador garante que só entram `String` e que o que sai já é `String`.

## 2. Conceitos

### O problema que generics resolvem

```java
List names = new ArrayList();   // sem tipo (antes do Java 5)
names.add("Ana");
names.add(42);                  // compila
String n = (String) names.get(1); // ClassCastException na execução

List<String> safe = new ArrayList<>();
safe.add(42);                   // não compila: o erro aparece antes
```

### Classe genérica

```java
public class Box<T> {
    private final T content;
    public Box(T content) { this.content = content; }
    public T get() { return content; }
}

Box<String> b = new Box<>("oi");   // <> (diamond): o compilador deduz
String s = b.get();                // sem cast
```

Convenção de nomes: `T` (type), `E` (element), `K`/`V` (key/value), `R` (result). Vários parâmetros: `Pair<A, B>`, `Map<K, V>`.

Generics só aceitam **tipos de referência**: `Box<Integer>`, não `Box<int>`. O *autoboxing* converte `int` ↔ `Integer` sozinho.

### Método genérico

```java
public static <T extends Comparable<T>> T max(List<T> list) { ... }

CalculationService.max(List.of(3, 9, 4));          // T = Integer
CalculationService.max(List.of("pera", "uva"));    // T = String
```

O `<T ...>` antes do tipo de retorno declara o parâmetro de tipo do método.

### Tipo limitado (bounded)

`<T extends Comparable<T>>` quer dizer: "qualquer T, **desde que** seja comparável". Sem o limite, `item.compareTo(max)` não compila, porque o compilador não sabe se `T` tem `compareTo`. Aqui `extends` vale tanto para classe quanto para interface.

**Detalhe que aparece no exercício 11.3:** `LocalDate` implementa `Comparable<ChronoLocalDate>`, não `Comparable<LocalDate>`. Com `<T extends Comparable<T>>`, uma lista de datas não compila. A assinatura mais flexível é:

```java
<T extends Comparable<? super T>>   // "T é comparável com T ou com algum supertipo de T"
```

É a mesma que `Collections.max` usa.

### Curingas: `? extends` e `? super`

`List<Integer>` **não** é `List<Number>`, mesmo `Integer` sendo `Number`. Se fosse, daria para colocar um `Double` dentro de uma lista de inteiros. Curingas resolvem os casos legítimos:

| Curinga | Aceita | Pode | Exemplo |
| --- | --- | --- | --- |
| `List<? extends Number>` | `List<Integer>`, `List<Double>`... | **ler** como `Number` | `sum(numbers)` |
| `List<? super Integer>` | `List<Integer>`, `List<Number>`, `List<Object>` | **escrever** `Integer` | `addOneToThree(target)` |

Regra **PECS**: *Producer Extends, Consumer Super*. Se a lista te entrega dados, `extends`. Se recebe dados, `super`.

### Type erasure e o `Class<T>`

Depois de compilado, o `<T>` some (*type erasure*). Por isso, dentro de um método genérico, não dá para fazer `new T()`, `T.class` ou `instanceof T`. Quando o código precisa saber o tipo em tempo de execução, ele recebe um **type token**:

```java
<T> T convert(String text, Class<T> type);

int age = converter.convert("42", Integer.class);
Movie m = mapper.readValue(json, Movie.class);   // bibliotecas de JSON fazem assim
```

### Generics no dia a dia

Você já usa: `List<T>`, `Map<K, V>`, `Optional<T>`, `Comparator<T>`. No Spring, `JpaRepository<Customer, Long>` é uma interface genérica: o framework escreve `save`, `findById` e `findAll` uma vez para qualquer entidade. O exercício 11.2 é uma versão de brinquedo disso.

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`RawListProblem.java`](../exemplos/oop/m11_generics/RawListProblem.java) | Lista sem tipo e o `ClassCastException` |
| [`Box.java`](../exemplos/oop/m11_generics/Box.java) · [`Pair.java`](../exemplos/oop/m11_generics/Pair.java) | Classes genéricas com um e dois parâmetros |
| [`CalculationService.java`](../exemplos/oop/m11_generics/CalculationService.java) | Método genérico com tipo limitado |
| [`WildcardsDemo.java`](../exemplos/oop/m11_generics/WildcardsDemo.java) | `? extends` para ler, `? super` para escrever |
| [`TypeTokenDemo.java`](../exemplos/oop/m11_generics/TypeTokenDemo.java) | `convert(text, Class<T>)`: por que o tipo vira parâmetro |
| [`GenericsDemo.java`](../exemplos/oop/m11_generics/GenericsDemo.java) | Tudo em uso |

## 4. Erros comuns

- **Usar raw types** (`List` sem `<>`) "para simplificar". Você perde toda a checagem.
- **Achar que `List<Integer>` é uma `List<Number>`.** Use `List<? extends Number>` no parâmetro.
- **Tentar `new T()`** ou `new T[10]`. Receba um `Class<T>` ou um `Supplier<T>`, ou use uma `List<T>`.
- **Genérico demais.** `Repository<T, ID, S, R>` com quatro parâmetros que ninguém entende. Generics existem para tirar repetição real.
- **`<T extends Comparable<T>>` quando `? super T` era o certo**, quebrando com `LocalDate` e subclasses.

## 5. Exercícios

| # | Classe | O que fazer |
| --- | --- | --- |
| 11.1 | [`GenericStack<T>`](../exercicios/oop/m11_generics/exercise/GenericStack.java) | Pilha genérica com `push`, `pop`, `peek` e erros para pilha vazia |
| 11.2 | [`InMemoryRepository<T extends Entity>`](../exercicios/oop/m11_generics/exercise/InMemoryRepository.java) | Repositório genérico com `save`, `findById` (`Optional`), `findAll`, `deleteById` |
| 11.3 | [`Stats.minMax`](../exercicios/oop/m11_generics/exercise/Stats.java) | Menor e maior de qualquer lista comparável, devolvendo `Pair<T, T>` |

```bash
./mvnw test -Dtest='oop/m11_generics/**'
```

`Optional<T>` (exercício 11.2) é uma caixa que pode estar vazia. É a forma moderna de dizer "pode não ter resultado" sem devolver `null`. A aula 12 usa mais.

**Desafio extra (sem teste):** acrescente a `InMemoryRepository` o método `List<T> findAll(Predicate<T> filter)` e use com uma lambda.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Que vantagem <code>GenericStack&lt;String&gt;</code> tem sobre uma pilha de <code>Object</code>?</summary>

O compilador só deixa entrar `String` e o que sai já é `String`, sem cast. Erros de tipo aparecem na compilação, não em produção.
</details>

<details>
<summary>2. Por que <code>max</code> precisa de <code>T extends Comparable&lt;...&gt;</code>?</summary>

Para poder chamar `compareTo`. Sem o limite, `T` pode ser qualquer coisa, e o compilador não garante que o método existe.
</details>

<details>
<summary>3. Por que <code>List&lt;Integer&gt;</code> não pode ser passada onde se espera <code>List&lt;Number&gt;</code>?</summary>

Porque quem recebe uma `List<Number>` pode adicionar um `Double`, o que estragaria a lista de inteiros. `List<? extends Number>` aceita, mas proíbe adicionar.
</details>

<details>
<summary>4. Por que métodos como <code>readValue(json, Movie.class)</code> pedem o <code>Class</code>?</summary>

Por causa do type erasure: em tempo de execução o método não sabe qual é o `T`. O `Class<T>` informa o tipo para criar o objeto certo.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 10 min | `RawListProblem`: rodar e ver o `ClassCastException`. |
| 20 min | `Box<T>`, `Pair<A, B>`, diamond, autoboxing. |
| 20 min | Método genérico e `extends Comparable`. Mostrar o erro com `LocalDate` e a correção com `? super T`. |
| 15 min | Curingas e PECS com `WildcardsDemo`. Type erasure com `TypeTokenDemo`. |
| 45 min | Exercícios 11.1 a 11.3. Ligar o 11.2 ao `JpaRepository` do Spring. |
| 10 min | Perguntas da seção 6. |

## Resumo

- Generics: código escrito uma vez, seguro para vários tipos, sem cast.
- `<T extends X>` limita o tipo e libera os métodos de `X`.
- `? extends` para ler, `? super` para escrever (PECS).
- O tipo genérico some depois de compilado; quando é preciso, passe um `Class<T>`.

---

[← Aula 10](10-equals-hashcode-comparable.md) · [Início](../README.md) · Próxima: [Aula 12: Coleções e streams →](12-colecoes-e-streams.md)
