# Aula 04: Relacionamentos entre objetos

> **Objetivo:** reconhecer e implementar associação, dependência, agregação e composição, ler e desenhar diagramas de classe UML e decidir quem cria e quem é dono de cada objeto.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 03](03-encapsulamento.md) | 2h | [exemplos](../exemplos/oop/m04_relationships) · [exercícios](../exercicios/oop/m04_relationships/exercise) · [testes](../testes/oop/m04_relationships/exercise) |

---

## 1. A ideia central

Sistemas reais não são um objeto sozinho. Um pedido tem itens, um curso tem alunos, um professor dá aulas. A pergunta desta aula é: **qual o tipo de vínculo entre dois objetos?** A resposta define quem cria quem, quem guarda a referência e o que acontece quando um deles deixa de existir.

## 2. Os quatro relacionamentos

Do mais fraco para o mais forte:

| Relacionamento | Frase que descreve | Guarda referência? | Ciclo de vida | Exemplo |
| --- | --- | --- | --- | --- |
| **Dependência** | "usa" | não, só recebe como parâmetro | independente | `Order.checkout(Coupon)` |
| **Associação** | "conhece" | sim | independente | `Course` → `Teacher` |
| **Agregação** | "tem", mas a parte vive sozinha | sim, a parte vem de fora | independente | `Course` → `Student` |
| **Composição** | "é feito de", a parte não vive sozinha | sim, o todo cria a parte | a parte morre com o todo | `Order` → `OrderLine` |

### Dependência

```java
public double checkout(Coupon coupon) {   // usa e esquece
    return Math.max(total() - coupon.getDiscount(), 0);
}
```

### Associação e agregação

```java
private Teacher teacher;                        // associação
private final List<Student> students = ...;     // agregação

public void enroll(Student student) {           // o aluno já existe, vem de fora
    students.add(student);
}
```

O mesmo aluno pode estar em vários cursos. Se o curso for apagado, os alunos continuam.

### Composição

```java
public void addLine(Product product, int quantity) {
    lines.add(new OrderLine(product, quantity));   // o pedido cria a parte
}
```

O construtor de `OrderLine` é package-private: de fora do pacote, ninguém cria uma linha solta. Uma linha de pedido sem pedido não faz sentido.

> Em Java, agregação e composição ficam no mesmo tipo de código (um atributo que guarda outro objeto). A diferença está nas **decisões**: quem cria a parte, se ela é compartilhada e se é exposta para fora.

### Diagrama de classes (UML)

```mermaid
classDiagram
    direction LR
    Course --> Teacher : associação
    Course o-- "0..*" Student : agregação
    Order *-- "1..*" OrderLine : composição
    OrderLine --> Product
    Order ..> Coupon : dependência

    class Course {
        -String title
        +enroll(Student)
        +assignTeacher(Teacher)
    }
    class Order {
        +addLine(Product, int)
        +total() double
        +checkout(Coupon) double
    }
```

| Símbolo | Significado |
| --- | --- |
| `-->` seta simples | associação |
| `o--` losango vazio | agregação |
| `*--` losango cheio | composição |
| `..>` seta tracejada | dependência |
| `0..*`, `1..*`, `0..1` | multiplicidade: quantos objetos do outro lado |

O GitHub desenha diagramas Mermaid direto no Markdown. Use isso nos seus READMEs.

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`Course.java`](../exemplos/oop/m04_relationships/Course.java) | Associação com `Teacher` e agregação de `Student` |
| [`Order.java`](../exemplos/oop/m04_relationships/Order.java) + [`OrderLine.java`](../exemplos/oop/m04_relationships/OrderLine.java) | Composição: o pedido cria as linhas |
| [`Order.checkout`](../exemplos/oop/m04_relationships/Order.java) + [`Coupon.java`](../exemplos/oop/m04_relationships/Coupon.java) | Dependência |
| [`RelationshipsDemo.java`](../exemplos/oop/m04_relationships/RelationshipsDemo.java) | Um aluno em dois cursos; pedido com cupom |

Outros pares para discutir com a turma: pessoa–endereço, disciplina–aluno, compra–cupom.

## 4. Erros comuns

- **Guardar como atributo o que é só dependência.** Uma `Purchase` que guarda o `Coupon` num atributo sem precisar dele depois. Se só usa dentro de um método, receba por parâmetro.
- **Composição com a parte criada fora.** Se `new OrderLine(...)` aparece no `main`, qualquer um cria linhas inválidas ou compartilha a mesma linha entre dois pedidos.
- **Expor a lista de partes** e deixar alterarem por fora (aula 03).
- **Relacionamento bidirecional sem necessidade.** `Course` conhecer `Student` e `Student` conhecer `Course` obriga a manter os dois lados sincronizados. Comece com uma direção só.

## 5. Exercícios

| # | Classes | O que fazer |
| --- | --- | --- |
| 4.1 | [`CartItem`](../exercicios/oop/m04_relationships/exercise/CartItem.java) + [`ShoppingCart`](../exercicios/oop/m04_relationships/exercise/ShoppingCart.java) | Carrinho composto por itens: somar quantidade do mesmo produto, total, remover |
| 4.2 | [`Library`](../exercicios/oop/m04_relationships/exercise/Library.java) | Biblioteca que agrega livros: emprestar, devolver, buscar |

```bash
./mvnw test -Dtest='oop/m04_relationships/**'
```

**Desafio extra (sem teste):** desenhe em Mermaid o diagrama do seu exercício 4.1 e do 4.2, com multiplicidades.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Qual a diferença prática entre agregação e composição?</summary>

Na agregação, a parte existe por conta própria e pode ser compartilhada (o aluno está em vários cursos). Na composição, o todo cria e é dono da parte, que não existe sem ele (a linha do pedido).
</details>

<details>
<summary>2. <code>Order</code> recebe <code>Coupon</code> em <code>checkout()</code> e não guarda. Que relacionamento é esse?</summary>

Dependência: o pedido usa o cupom temporariamente.
</details>

<details>
<summary>3. Por que o construtor de <code>CartItem</code> é package-private?</summary>

Para que só o `ShoppingCart` (mesmo pacote) crie itens. Isso reforça a composição: de fora, só se adiciona produto e quantidade ao carrinho.
</details>

<details>
<summary>4. No <code>ShoppingCart</code>, por que comparar produtos com <code>==</code> funciona aqui, e quando deixaria de funcionar?</summary>

Funciona porque o teste usa o mesmo objeto `Product`. Se o produto viesse de outro lugar (um banco de dados, por exemplo), seriam objetos diferentes com o mesmo conteúdo, e seria preciso `equals` (aula 10).
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 15 min | Turma classifica pares do mundo real: carro–motor, carro–motorista, casa–cômodo, time–jogador. |
| 25 min | Os quatro relacionamentos com o código de `Course` e `Order`. |
| 15 min | Desenhar o diagrama Mermaid juntos e ler os símbolos. |
| 50 min | Exercícios 4.1 e 4.2. |
| 15 min | Perguntas da seção 6; discutir a pergunta 4 como gancho para a aula 10. |

## Resumo

- Dependência usa, associação conhece, agregação tem (parte independente), composição é feito de (parte morre com o todo).
- Na composição, o todo cria a parte e não a expõe para alteração.
- UML: seta simples, losango vazio, losango cheio, seta tracejada. Mermaid desenha isso no GitHub.

---

[← Aula 03](03-encapsulamento.md) · [Início](../README.md) · Próxima: [Aula 05: Herança →](05-heranca.md)
