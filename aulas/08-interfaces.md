# Aula 08: Interfaces

> **Objetivo:** definir contratos com interfaces, implementar várias na mesma classe, programar para a interface em vez da implementação e usar métodos `default`, `static` e lambdas.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 07](07-classes-abstratas.md) | 2h | [exemplos](../exemplos/oop/m08_interfaces) · [exercícios](../exercicios/oop/m08_interfaces/exercise) · [testes](../testes/oop/m08_interfaces/exercise) |

---

## 1. A ideia central

Uma tomada não sabe se do outro lado está um secador, um carregador ou uma geladeira. Ela define um **contrato** (formato do plugue, voltagem), e qualquer aparelho que cumpra o contrato funciona.

Interface em Java é esse contrato: diz **o que** um objeto sabe fazer, sem dizer **como**. Quem usa depende só do contrato e aceita qualquer implementação, inclusive as que ainda não existem.

## 2. Conceitos

### Declarar e implementar

```java
public interface Phone {
    void call(String number);   // public abstract por padrão
    void answer();
}

public class Smartphone implements Phone, WebBrowser, MusicPlayer {
    @Override
    public void call(String number) { ... }
    ...
}
```

- Uma classe **estende uma** classe, mas **implementa várias** interfaces.
- A classe concreta precisa implementar todos os métodos abstratos de todas as interfaces.
- Interface também é **tipo**: `Phone p = new Smartphone();` (pela variável `p`, só se enxergam os métodos de `Phone`).
- Classes sem nenhuma relação de herança podem cumprir o mesmo contrato (`Product` e `Service` no exercício 8.2).

### Programar para a interface

```java
List<String> names = new ArrayList<>();   // e não ArrayList<String> names
void process(Logger logger) { ... }        // e não process(ConsoleLogger logger)
```

Trocar `ArrayList` por `LinkedList`, ou o logger de console por um de arquivo, não quebra nada. É assim que o Spring injeta dependências: seu `@Service` recebe um `Repository` (interface), e o framework entrega a implementação.

### Métodos `default` e `static`

```java
@FunctionalInterface
public interface Logger {
    void log(String message);                          // abstrato

    default void info(String message) {                // pronto, pode ser sobrescrito
        log("INFO  " + message);
    }

    static Logger console() {                          // chamado como Logger.console()
        return message -> System.out.println(message);
    }
}
```

`default` permite acrescentar métodos a uma interface sem quebrar quem já a implementa. Foi assim que `List` ganhou `forEach` e `removeIf` no Java 8.

### Interface funcional e lambda

Interface com **um único método abstrato** pode ser implementada com uma lambda:

```java
PaymentMethod halfPrice = amount -> amount / 2;
Logger shout = message -> System.out.println(message.toUpperCase());
```

A lambda é a implementação daquele único método. `@FunctionalInterface` é opcional, mas faz o compilador garantir que só existe um. A biblioteca padrão já tem várias: `Comparator`, `Runnable`, `Predicate`, `Function`.

### Classe abstrata ou interface?

| Use interface quando | Use classe abstrata quando |
| --- | --- |
| quer definir **capacidade** ("sabe pagar", "é tributável") | quer compartilhar **estado e código** entre parentes próximos |
| classes sem relação precisam cumprir o contrato | todas as subclasses são "é um" da mesma família |
| uma classe pode precisar de vários contratos | precisa de construtor e atributos de instância |

Na dúvida, comece pela interface. Muitas vezes as duas aparecem juntas: interface pública + classe abstrata com o código comum.

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`Phone`](../exemplos/oop/m08_interfaces/Phone.java), [`WebBrowser`](../exemplos/oop/m08_interfaces/WebBrowser.java), [`MusicPlayer`](../exemplos/oop/m08_interfaces/MusicPlayer.java) → [`Smartphone`](../exemplos/oop/m08_interfaces/Smartphone.java) | Uma classe cumprindo três contratos |
| [`Logger.java`](../exemplos/oop/m08_interfaces/Logger.java) | Método abstrato, `default`, `static`, interface funcional |
| [`MemoryLogger.java`](../exemplos/oop/m08_interfaces/MemoryLogger.java) | Outra implementação do mesmo contrato |
| [`InterfacesDemo.java`](../exemplos/oop/m08_interfaces/InterfacesDemo.java) | Mesmo objeto visto por cada interface, lambdas, `List` x `ArrayList` |

```mermaid
classDiagram
    Phone <|.. Smartphone
    WebBrowser <|.. Smartphone
    MusicPlayer <|.. Smartphone
    class Phone {
        <<interface>>
        +call(String)
        +answer()
    }
    class WebBrowser {
        <<interface>>
        +open(String)
        +newTab()
    }
    class MusicPlayer {
        <<interface>>
        +play(String)
        +pause()
    }
```

Em UML, a implementação de interface usa seta tracejada com triângulo (`<|..`).

## 4. Erros comuns

- **Prefixo `I` no nome** (`IConta`, `IConverteDado`). É convenção de C#. Em Java, a interface leva o nome do conceito (`Account`, `Converter`) e a implementação ganha o detalhe (`JsonConverter`).
- **Interface com um monte de métodos** que nenhuma classe usa todos. Prefira várias interfaces pequenas (aula 14, ISP).
- **Declarar a variável com a classe concreta** sem necessidade: `ArrayList<String> list`.
- **Criar interface para tudo**, mesmo com uma implementação só e sem perspectiva de outra. Interface tem custo de leitura; crie quando houver mais de uma implementação ou um limite claro (como entre serviço e repositório).
- **Lógica pesada em métodos `default`.** Eles servem para conveniência e evolução da interface, não para transformar a interface em classe abstrata.

## 5. Exercícios

| # | Classes | O que fazer |
| --- | --- | --- |
| 8.1 | [`PaymentMethod`](../exercicios/oop/m08_interfaces/exercise/PaymentMethod.java) (pronta) → [`CreditCard`](../exercicios/oop/m08_interfaces/exercise/CreditCard.java), [`Pix`](../exercicios/oop/m08_interfaces/exercise/Pix.java), [`BankSlip`](../exercicios/oop/m08_interfaces/exercise/BankSlip.java) + [`Checkout`](../exercicios/oop/m08_interfaces/exercise/Checkout.java) | Três formas de pagamento e um checkout que aceita qualquer uma, até lambda |
| 8.2 | [`Taxable`](../exercicios/oop/m08_interfaces/exercise/Taxable.java) (pronta) → [`Product`](../exercicios/oop/m08_interfaces/exercise/Product.java), [`Service`](../exercicios/oop/m08_interfaces/exercise/Service.java) + [`TaxCalculator`](../exercicios/oop/m08_interfaces/exercise/TaxCalculator.java) | Duas classes sem parentesco cumprindo o mesmo contrato |

```bash
./mvnw test -Dtest='oop/m08_interfaces/**'
```

**Desafio extra (sem teste):** crie `FileLogger implements Logger` que grava em um arquivo e troque o logger do `InterfacesDemo` sem mudar o método `process`.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Por que Java permite implementar várias interfaces, mas estender só uma classe?</summary>

Classes trazem estado e implementação; herdar de duas criaria conflitos (qual atributo, qual método vale). Interfaces são contratos, sem estado de instância, então combinar vários não causa esse problema.
</details>

<details>
<summary>2. Pela variável <code>Phone p = new Smartphone();</code>, dá para chamar <code>p.play("x")</code>?</summary>

Não. O tipo da variável é `Phone`, e `Phone` não tem `play`. O objeto tem, mas o compilador só olha o contrato da variável.
</details>

<details>
<summary>3. O que torna uma interface "funcional"?</summary>

Ter exatamente um método abstrato. Aí ela pode ser implementada com lambda. Métodos `default` e `static` não contam.
</details>

<details>
<summary>4. Que vantagem <code>Checkout</code> tem por receber <code>PaymentMethod</code> e não <code>Pix</code>?</summary>

Aceita qualquer forma de pagamento, inclusive as que forem criadas depois, sem mudar uma linha do `Checkout`.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 10 min | Analogia da tomada. Turma lista "capacidades" de objetos do dia a dia (ligar, carregar, pagar). |
| 20 min | `Smartphone` com três interfaces e o mesmo objeto visto por cada variável. |
| 20 min | `Logger`: `default`, `static`, `MemoryLogger` e lambda. |
| 10 min | Tabela classe abstrata x interface. |
| 50 min | Exercícios 8.1 e 8.2. |
| 10 min | Perguntas da seção 6. Gancho: Spring injeta implementações de interfaces. |

## Resumo

- Interface é contrato: o que fazer, não como.
- Uma classe implementa várias interfaces; classes sem parentesco podem cumprir o mesmo contrato.
- Programe para a interface: variáveis e parâmetros com o tipo mais genérico que serve.
- `default` traz implementação pronta, `static` traz utilitários, e interface funcional aceita lambda.

---

[← Aula 07](07-classes-abstratas.md) · [Início](../README.md) · Próxima: [Aula 09: Exceções →](09-excecoes.md)
