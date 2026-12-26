# Aula 13: Java moderno para POO

> **Objetivo:** usar `enum` para conjuntos fixos de valores, `record` para dados imutáveis, `sealed` para hierarquias fechadas e `switch` com pattern matching, além de `var` e text blocks.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 12](12-colecoes-e-streams.md) | 2h | [exemplos](../exemplos/oop/m13_modern_java) · [exercícios](../exercicios/oop/m13_modern_java/exercise) · [testes](../testes/oop/m13_modern_java/exercise) |

---

## 1. A ideia central

Muito do que fizemos à mão nas aulas anteriores o Java moderno faz por você:

| Antes | Agora |
| --- | --- |
| constantes `String` ou `int` para status | `enum` |
| classe imutável com construtor, getters, `equals`, `hashCode`, `toString` (aulas 03 e 10) | `record` em uma linha |
| hierarquia aberta e cascata de `instanceof` (aula 06) | `sealed` + `switch` que o compilador confere |

## 2. Conceitos

### `enum`

```java
public enum TaskStatus {
    TODO("A fazer"),
    IN_PROGRESS("Em andamento"),
    DONE("Concluída");

    private final String label;

    TaskStatus(String label) { this.label = label; }   // construtor sempre private

    public String getLabel() { return label; }
}
```

- Cada constante é **um objeto único**. Comparar com `==` é seguro.
- Pode ter atributos, construtor e métodos, e implementar interfaces.
- `values()` lista todas, `valueOf("DONE")` converte texto (inválido lança `IllegalArgumentException`), `name()` e `ordinal()` dão o nome e a posição.
- `EnumMap` e `EnumSet` são coleções otimizadas para enums.

Com status em `String`, nada impede `"concluido"`, `"Concluído"` e `"DONE"` coexistirem no banco e o filtro não achar metade dos registros. Com `enum`, valores inválidos nem compilam.

### `record`

```java
public record Money(BigDecimal amount, String currency) {

    public Money {                              // construtor compacto: só validação
        if (amount == null || amount.signum() < 0) {
            throw new IllegalArgumentException("Valor inválido: " + amount);
        }
    }

    public Money plus(Money other) {            // "alterar" = criar outro
        return new Money(amount.add(other.amount), currency);
    }
}
```

O compilador gera: atributos `private final`, construtor com todos os componentes, acessores `amount()` e `currency()` (sem `get`), `equals`, `hashCode` e `toString`.

| Bom para | Não serve para |
| --- | --- |
| DTOs de API (`record CustomerResponse(...)`), valores (`Money`, `Point`), chaves de `Map`, resultados de método | entidades com estado que muda (conta com saldo), entidades JPA, hierarquias (record não pode estender classe) |

### `sealed`

```java
public sealed interface Shape permits Shape.Circle, Shape.Square, Shape.Rectangle {
    record Circle(double radius) implements Shape {}
    record Square(double side) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
}
```

`sealed` lista **todos** os subtipos permitidos. Ninguém de fora cria outro. As subclasses precisam ser `final`, `sealed` ou `non-sealed` (records já são `final`).

### `switch` com pattern matching

```java
static double area(Shape shape) {
    return switch (shape) {
        case Shape.Circle(double r) -> Math.PI * r * r;            // record pattern: extrai o raio
        case Shape.Square(double side) -> side * side;
        case Shape.Rectangle(double w, double h) -> w * h;
    };                                                             // sem default!
}
```

- Como `Shape` é `sealed`, o compilador sabe que os três casos cobrem tudo. Se alguém acrescentar `Triangle` ao `permits`, este `switch` **para de compilar** até ser atualizado.
- `case Circle c when c.radius() > 10 ->` acrescenta uma condição (*guard*).

Isso parece contradizer a aula 06 ("evite cascata de `instanceof`"), mas não contradiz: o problema da cascata era o **esquecimento silencioso** quando surgia um tipo novo. Com `sealed` + `switch`, o compilador pega o esquecimento.

**Polimorfismo ou `switch`?**

- Polimorfismo (método em cada classe) quando **tipos novos** aparecem com frequência.
- `sealed` + `switch` quando os tipos são fixos e **operações novas** aparecem com frequência (taxa, descrição, validação...), sem espalhar cada regra por todas as classes.

### Outras novidades úteis

```java
var names = new ArrayList<String>();      // tipo deduzido (continua tipado)

String kind = switch (day) {              // switch como expressão, sem break
    case 1, 7 -> "fim de semana";
    default -> "dia útil";
};

String json = """
        { "name": "Ana" }
        """;                                // text block

if (value instanceof List<?> list && !list.isEmpty()) { ... }   // pattern no instanceof
```

**Java 25: arquivo de código compacto.** Para um programa pequeno ou a primeira aula, não é mais preciso escrever classe e `public static void main(String[] args)`:

```java
void main() {
    IO.println("Olá, mundo!");
}
```

Salve como `Hello.java` e rode com `java Hello.java`.

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`TaskStatus.java`](../exemplos/oop/m13_modern_java/TaskStatus.java) + [`EnumDemo.java`](../exemplos/oop/m13_modern_java/EnumDemo.java) | Enum com atributo e método, `values`, `valueOf`, `EnumMap` |
| [`Money.java`](../exemplos/oop/m13_modern_java/Money.java) + [`RecordDemo.java`](../exemplos/oop/m13_modern_java/RecordDemo.java) | Record com construtor compacto, fábrica e imutabilidade, usando `BigDecimal` |
| [`Shape.java`](../exemplos/oop/m13_modern_java/Shape.java) + [`SealedDemo.java`](../exemplos/oop/m13_modern_java/SealedDemo.java) | Interface `sealed`, records, `switch` exaustivo com record patterns e `when` |
| [`ModernSyntaxDemo.java`](../exemplos/oop/m13_modern_java/ModernSyntaxDemo.java) | `var`, switch como expressão, text block, pattern no `instanceof` |

## 4. Erros comuns

- **Status, tipos e categorias como `String` solta.** Use `enum`.
- **Guardar `ordinal()` no banco.** Se alguém reordenar as constantes, os dados mudam de significado. Guarde `name()` (no JPA, `@Enumerated(EnumType.STRING)`).
- **Record com lista mutável.** `record Team(List<String> members)` é imutável só na casca: quem tem a lista altera. Faça cópia no construtor compacto: `members = List.copyOf(members);`.
- **Usar record como entidade JPA**, que precisa de construtor vazio e atributos mutáveis.
- **`default` em switch sobre `sealed`.** Ele desliga a checagem do compilador: um tipo novo cai no `default` em silêncio.
- **`var` em tudo.** `var x = service.process();` esconde o tipo de quem lê. Use quando o lado direito deixa o tipo óbvio.

## 5. Exercícios

| # | Classes | O que fazer |
| --- | --- | --- |
| 13.1 | [`OrderStatus`](../exercicios/oop/m13_modern_java/exercise/OrderStatus.java) (enum) + [`Order`](../exercicios/oop/m13_modern_java/exercise/Order.java) | Regras de transição de status no próprio enum; pedido que recusa transições inválidas e guarda histórico |
| 13.2 | [`Price`](../exercicios/oop/m13_modern_java/exercise/Price.java) (record) | Preço em centavos com validação no construtor compacto, `plus`, `times`, `format` |
| 13.3 | [`PaymentRules`](../exercicios/oop/m13_modern_java/exercise/PaymentRules.java) sobre [`Payment`](../exercicios/oop/m13_modern_java/exercise/Payment.java) (sealed) | Taxa e descrição por tipo com `switch` exaustivo |

```bash
./mvnw test -Dtest='oop/m13_modern_java/**'
```

**Desafio extra (sem teste):** acrescente `BankSlipPayment` ao `permits` de `Payment` e veja o compilador apontar cada `switch` que precisa do caso novo.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Por que é seguro comparar enums com <code>==</code>?</summary>

Cada constante existe uma única vez na JVM. Não há duas instâncias de `TaskStatus.DONE`.
</details>

<details>
<summary>2. O que o compilador gera em <code>record Price(long cents, String currency)</code>?</summary>

Atributos `private final`, construtor com os dois componentes, acessores `cents()` e `currency()`, `equals`, `hashCode` e `toString`.
</details>

<details>
<summary>3. Por que o <code>switch</code> sobre <code>Payment</code> não precisa de <code>default</code>?</summary>

`Payment` é `sealed`: o compilador sabe que só existem `CardPayment`, `PixPayment` e `CashPayment` e confere que os três estão cobertos.
</details>

<details>
<summary>4. Quando preferir polimorfismo e quando preferir <code>sealed</code> + <code>switch</code>?</summary>

Polimorfismo quando surgem tipos novos com frequência. `sealed` + `switch` quando os tipos são fixos e surgem operações novas com frequência.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 20 min | Enum: trocar um status `String` por `TaskStatus` ao vivo. `EnumDemo`. |
| 20 min | Record: reescrever o `PointValue` da aula 10 como `record` e comparar o tamanho. `Money` com `BigDecimal`. |
| 20 min | `sealed` + `switch`: `SealedDemo`. Acrescentar um tipo ao `permits` e ver o erro. |
| 5 min | `var`, text block, `void main()` do Java 25. |
| 45 min | Exercícios 13.1 a 13.3. |
| 10 min | Perguntas da seção 6. |

## Resumo

- `enum` para conjuntos fixos de valores, com atributos e regras.
- `record` para dados imutáveis; validação no construtor compacto.
- `sealed` fecha a hierarquia; `switch` com patterns cobre todos os casos e o compilador confere.
- `var`, switch expression e text blocks deixam o código mais curto sem perder tipos.

---

[← Aula 12](12-colecoes-e-streams.md) · [Início](../README.md) · Próxima: [Aula 14: Princípios de design →](14-principios-de-design.md)
