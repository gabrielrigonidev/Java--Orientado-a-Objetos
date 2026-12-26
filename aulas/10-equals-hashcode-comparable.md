# Aula 10: `equals`, `hashCode`, `toString`, `Comparable` e `Comparator`

> **Objetivo:** definir quando dois objetos são "iguais", fazer `HashSet` e `HashMap` funcionarem com suas classes, dar uma representação legível aos objetos e ordená-los de formas diferentes.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 09](09-excecoes.md) | 2h | [exemplos](../exemplos/oop/m10_object_methods) · [exercícios](../exercicios/oop/m10_object_methods/exercise) · [testes](../testes/oop/m10_object_methods/exercise) |

---

## 1. A ideia central

Na aula 01 vimos que `==` compara referências: "é o mesmo objeto?". Mas muitas vezes a pergunta é outra: "estes dois objetos representam a mesma coisa?". Dois `Book` com o mesmo ISBN são o mesmo livro, mesmo que tenham sido criados em lugares diferentes.

`Object` já traz `equals`, `hashCode` e `toString`, e as coleções do Java dependem deles. Sobrescrevê-los direito é o que faz `contains`, `remove`, `HashSet` e `HashMap` funcionarem com as suas classes.

## 2. Conceitos

### `equals`

```java
@Override
public boolean equals(Object o) {
    if (this == o) return true;                          // mesmo objeto
    if (!(o instanceof PointValue other)) return false;  // null ou outro tipo
    return x == other.x && y == other.y;                 // compara o que define a identidade
}
```

- O parâmetro é `Object`, não `PointValue`. Com outro tipo de parâmetro, é sobrecarga, e as coleções continuam chamando o `equals` de `Object`. `@Override` pega esse erro.
- Escolha os campos que definem a identidade lógica: ISBN para livro, CPF para pessoa, `x` e `y` para ponto.

### `hashCode`: o contrato

> Se `a.equals(b)` é `true`, então `a.hashCode() == b.hashCode()` **precisa** ser `true`.

`HashSet` e `HashMap` usam o `hashCode` para achar a "gaveta" do objeto antes de chamar `equals`. Se dois objetos iguais têm hashes diferentes, o set procura na gaveta errada e não acha. Regra prática: **use os mesmos campos nos dois**.

```java
@Override
public int hashCode() {
    return Objects.hash(x, y);
}
```

O contrário não é exigido: objetos diferentes podem ter o mesmo hash (colisão). Só deixa a busca um pouco mais lenta.

### `toString`

Para logs, debug e mensagens. Sem sobrescrever, você vê `Book@6d06d69c`.

### `String`: `==` x `equals`

```java
String a = "java";
String b = new String("java");
a == b;        // false
a.equals(b);   // true
```

Compare strings **sempre** com `equals`. Às vezes `==` funciona por acaso (literais iguais são reaproveitados pela JVM), o que torna o bug mais difícil de achar.

### `Comparable`: a ordem natural

```java
public class Product implements Comparable<Product> {
    @Override
    public int compareTo(Product other) {
        return Double.compare(this.price, other.price);
    }
}
```

`compareTo` devolve **negativo** (este vem antes), **zero** (empate) ou **positivo** (este vem depois). Com isso, `Collections.sort`, `Collections.max`, `TreeSet` e `TreeMap` funcionam.

Evite `return (int) (this.price - other.price)`: arredonda diferenças pequenas para 0 e pode estourar com números grandes. Use `Integer.compare`, `Double.compare`.

### `Comparator`: outras ordens

```java
products.sort(Comparator.comparing(Product::getName));

products.sort(Comparator.comparingDouble(Product::getPrice)
        .reversed()
        .thenComparing(Product::getName));
```

`Comparable` é uma só, dentro da classe. `Comparator` são quantas você quiser, fora dela. `Product::getName` é uma *method reference*, um atalho para a lambda `p -> p.getName()`.

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`Point.java`](../exemplos/oop/m10_object_methods/Point.java) | Sem `equals`: herda a comparação por referência |
| [`PointEqualsOnly.java`](../exemplos/oop/m10_object_methods/PointEqualsOnly.java) | `equals` sem `hashCode`: quebra o `HashSet` |
| [`PointValue.java`](../exemplos/oop/m10_object_methods/PointValue.java) | `equals`, `hashCode` e `toString` corretos |
| [`EqualsDemo.java`](../exemplos/oop/m10_object_methods/EqualsDemo.java) | Os três casos e a pegadinha da `String` |
| [`Product.java`](../exemplos/oop/m10_object_methods/Product.java) + [`SortingDemo.java`](../exemplos/oop/m10_object_methods/SortingDemo.java) | `Comparable` por preço e `Comparator` por nome e por preço decrescente |

## 4. Erros comuns

- **`equals` sem `hashCode`.** Funciona em `List`, falha em `HashSet`/`HashMap`.
- **`equals(Book other)`** em vez de `equals(Object o)`: vira sobrecarga e as coleções ignoram.
- **Comparar `String` com `==`.**
- **Campos mutáveis no `hashCode`** de objetos guardados em `HashSet`. Se o campo muda depois de inserir, o objeto "some" do set.
- **`compareTo` com subtração.**
- **`compareTo` incoerente com `equals`** em `TreeSet`: se dois objetos diferentes comparam como 0, o `TreeSet` considera duplicado e descarta um.

A IDE gera `equals` e `hashCode` (*Generate → equals() and hashCode()*). Use, mas entenda o que foi gerado e escolha os campos. Na aula 13, `record` gera os dois sozinho.

## 5. Exercícios

| # | Classes | O que fazer |
| --- | --- | --- |
| 10.1 | [`Book`](../exercicios/oop/m10_object_methods/exercise/Book.java) + [`BookComparators`](../exercicios/oop/m10_object_methods/exercise/BookComparators.java) | Igualdade por ISBN, `hashCode`, `toString`, e dois `Comparator` |
| 10.2 | [`Player`](../exercicios/oop/m10_object_methods/exercise/Player.java) + [`Leaderboard`](../exercicios/oop/m10_object_methods/exercise/Leaderboard.java) | Ordem natural de ranking com desempate e top N sem alterar a lista original |

```bash
./mvnw test -Dtest='oop/m10_object_methods/**'
```

**Desafio extra (sem teste):** coloque alguns `PointEqualsOnly` num `HashSet`, imprima o tamanho e explique para a turma por que vieram "duplicados".

## 6. Perguntas para checar o entendimento

<details>
<summary>1. O que acontece se dois objetos são <code>equals</code> mas têm <code>hashCode</code> diferente?</summary>

`HashSet` e `HashMap` procuram no lugar errado: `contains` devolve `false`, o set aceita duplicados e o map não acha a chave.
</details>

<details>
<summary>2. Dois objetos com o mesmo <code>hashCode</code> são necessariamente iguais?</summary>

Não. Colisão é permitida. O contrato só exige o sentido contrário: iguais têm o mesmo hash.
</details>

<details>
<summary>3. Quando usar <code>Comparable</code> e quando usar <code>Comparator</code>?</summary>

`Comparable` para a ordem natural, a mais óbvia do tipo, uma por classe. `Comparator` para qualquer outra ordem, ou para tipos que você não pode alterar.
</details>

<details>
<summary>4. Por que <code>Leaderboard.top</code> ordena uma cópia?</summary>

Porque a lista é de quem chamou. Reordená-la seria um efeito colateral inesperado (e falharia se ela fosse imutável, como `List.of`).
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 10 min | `new Point(1,2).equals(new Point(1,2))`: turma aposta no resultado. |
| 20 min | `equals` passo a passo e o contrato do `hashCode`. Rodar `EqualsDemo`. |
| 10 min | A pegadinha da `String`. |
| 20 min | `Comparable` e `Comparator` com `SortingDemo`. Method references. |
| 50 min | Exercícios 10.1 e 10.2. |
| 10 min | Perguntas da seção 6. |

## Resumo

- `==` compara referência; `equals` compara significado.
- Sobrescreveu `equals`, sobrescreva `hashCode` com os mesmos campos.
- `toString` para leitura humana.
- `Comparable` é a ordem natural; `Comparator` cria quantas ordens forem precisas.

---

[← Aula 09](09-excecoes.md) · [Início](../README.md) · Próxima: [Aula 11: Generics →](11-generics.md)
