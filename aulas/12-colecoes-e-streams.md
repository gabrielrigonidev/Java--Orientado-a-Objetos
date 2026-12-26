# Aula 12: Coleções e streams com objetos

> **Objetivo:** escolher entre `List`, `Set` e `Map` e suas implementações, iterar e remover sem erro, usar `Optional` e escrever consultas sobre listas de objetos com streams.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 11](11-generics.md) | 2h | [exemplos](../exemplos/oop/m12_collections) · [exercícios](../exercicios/oop/m12_collections/exercise) · [testes](../testes/oop/m12_collections/exercise) |

---

## 1. A ideia central

Quase todo sistema guarda **muitos** objetos: os alunos da turma, os itens do pedido, os produtos do estoque. A biblioteca de coleções do Java junta tudo que vimos até aqui: interfaces (`List`, `Set`, `Map`), implementações intercambiáveis, generics e `equals`/`hashCode`/`Comparable`.

Escolher a coleção certa deixa o código mais simples e mais rápido. Streams deixam as consultas mais curtas e legíveis.

## 2. Conceitos

### Qual coleção usar

| Preciso de... | Interface | Implementação comum |
| --- | --- | --- |
| ordem e repetidos, acesso por posição | `List` | `ArrayList` |
| sem repetidos | `Set` | `HashSet` (sem ordem), `LinkedHashSet` (ordem de inserção), `TreeSet` (ordenado) |
| achar por uma chave | `Map` | `HashMap`, `LinkedHashMap` (ordem de inserção), `TreeMap` (chaves ordenadas) |
| fila / pilha | `Deque` | `ArrayDeque` |

- `HashSet`/`HashMap` dependem de `equals` e `hashCode` (aula 10).
- `TreeSet`/`TreeMap` dependem de `Comparable` ou de um `Comparator`.
- Declare com a interface: `Map<String, Product> bySku = new LinkedHashMap<>();`.

### `Map` no dia a dia

```java
stock.put("mouse", 5);
stock.get("mouse");                    // 5, ou null se não existe
stock.getOrDefault("monitor", 0);      // 0 se não existe
stock.merge("mouse", 3, Integer::sum); // soma 3 ao valor atual (ou cria com 3)
for (Map.Entry<String, Integer> e : stock.entrySet()) { ... }
```

Buscar um produto por SKU numa `List` percorre a lista inteira. Num `Map`, é direto. Se o código vive procurando por uma chave, provavelmente queria um `Map`.

### Coleções imutáveis

`List.of(...)`, `Set.of(...)`, `Map.of(...)` e `List.copyOf(...)` criam coleções que não aceitam alteração (aula 03). Use para devolver dados sem expor o estado interno.

### Remover durante a iteração

```java
for (Integer n : numbers) {
    if (n % 2 == 0) numbers.remove(n);   // ConcurrentModificationException
}

numbers.removeIf(n -> n % 2 == 0);       // certo
```

Ou use `Iterator.remove()`. Rode [`RemoveWhileIteratingDemo`](../exemplos/oop/m12_collections/RemoveWhileIteratingDemo.java).

### `Optional`

Uma caixa que pode estar vazia. Melhor que devolver `null`, porque o tipo avisa quem chama:

```java
Optional<Product> found = inventory.findBySku("K1");
found.isPresent();
found.map(Product::getName).orElse("não encontrado");
found.orElseThrow(() -> new IllegalArgumentException("SKU não encontrado"));
```

Use `Optional` como **retorno**. Como atributo ou parâmetro, ele mais atrapalha do que ajuda.

### Streams

```java
List<String> approved = students.stream()          // fonte
        .filter(s -> s.getGrade() >= 7)            // intermediária: filtra
        .sorted(Comparator.comparingDouble(Student::getGrade).reversed())
        .map(Student::getName)                     // intermediária: transforma
        .toList();                                 // final: produz o resultado
```

| Operação | Faz |
| --- | --- |
| `filter` | mantém os que passam no teste |
| `map` | transforma cada elemento |
| `sorted` | ordena |
| `toList()`, `collect(...)` | junta o resultado |
| `count`, `sum`, `average`, `max`, `min` | reduz a um valor |
| `anyMatch`, `allMatch`, `noneMatch` | responde sim/não |
| `Collectors.groupingBy` | agrupa em um `Map` |

- Stream **não altera** a coleção original.
- Nada roda até a operação final.
- Laço e stream fazem a mesma coisa. Stream brilha em "filtrar, transformar, juntar". Para lógica com muitos passos e efeitos colaterais, o laço costuma ser mais claro.

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`CollectionsDemo.java`](../exemplos/oop/m12_collections/CollectionsDemo.java) | `List`, três tipos de `Set`, `Map` com `getOrDefault` e `merge`, coleções imutáveis |
| [`RemoveWhileIteratingDemo.java`](../exemplos/oop/m12_collections/RemoveWhileIteratingDemo.java) | O erro e duas formas certas |
| [`StreamsDemo.java`](../exemplos/oop/m12_collections/StreamsDemo.java) | Laço x stream, `filter`/`map`/`sorted`, `groupingBy`, `Optional`, `anyMatch` |

## 4. Erros comuns

- **Média calculada dentro do laço.** `media = soma / size()` a cada volta funciona, mas faz trabalho à toa e confunde quem lê. Some no laço, divida uma vez depois (e trate a lista vazia).
- **`List` usada como `Map`**, percorrendo tudo para achar por id.
- **Remover dentro do for-each.**
- **`Optional.get()` sem conferir.** É o mesmo que acessar `null`. Prefira `orElse`, `orElseThrow`, `map`.
- **Stream com efeito colateral** (`forEach` que altera outra lista). Use `collect`/`toList`.
- **Esperar ordem de um `HashSet`/`HashMap`.** Se a ordem importa, `LinkedHashSet`/`LinkedHashMap` ou `TreeSet`/`TreeMap`.

## 5. Exercícios

| # | Classe | O que fazer |
| --- | --- | --- |
| 12.1 | [`Inventory`](../exercicios/oop/m12_collections/exercise/Inventory.java) | Estoque com `Map` por SKU: cadastrar, repor, vender, estoque baixo ordenado, valor total, contagem por categoria, categorias ordenadas, produto mais valioso |

```bash
./mvnw test -Dtest='oop/m12_collections/**'
```

Sugestão: faça primeiro com laços, rode os testes, depois reescreva com streams e rode de novo. Os testes garantem que a refatoração não mudou o comportamento.

**Desafio extra (sem teste):** acrescente `Map<String, Double> valueByCategory()` usando `Collectors.groupingBy` com `Collectors.summingDouble`.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Você precisa guardar os e-mails dos inscritos sem repetir, na ordem de inscrição. Qual coleção?</summary>

`LinkedHashSet<String>`: sem repetidos e mantendo a ordem de inserção.
</details>

<details>
<summary>2. Por que <code>numbers.remove(n)</code> dentro de um for-each lança exceção?</summary>

O for-each usa um iterador que detecta que a lista foi alterada por fora dele e lança `ConcurrentModificationException`. Use `removeIf` ou `Iterator.remove()`.
</details>

<details>
<summary>3. Que vantagem <code>Optional&lt;Product&gt;</code> tem sobre devolver <code>null</code>?</summary>

O tipo deixa explícito que pode não haver resultado e oferece formas seguras de tratar (`orElse`, `orElseThrow`, `map`), em vez de um `NullPointerException` surpresa.
</details>

<details>
<summary>4. Uma stream com <code>filter</code> e <code>map</code>, mas sem operação final, faz alguma coisa?</summary>

Não. As operações intermediárias são preguiçosas; só rodam quando uma operação final (`toList`, `count`, `sum`...) é chamada.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 15 min | Tabela "qual coleção usar" com casos da turma. |
| 15 min | `CollectionsDemo`: `Set` sem repetidos, `Map` com `merge` contando palavras. |
| 10 min | `RemoveWhileIteratingDemo`. |
| 20 min | `StreamsDemo`: mesma consulta com laço e com stream. `Optional`. |
| 50 min | Exercício 12.1 (laço primeiro, depois stream). |
| 10 min | Perguntas da seção 6. |

## Resumo

- `List` para ordem e posição, `Set` para unicidade, `Map` para busca por chave.
- Declare com a interface e escolha a implementação pela necessidade de ordem.
- Remova com `removeIf` ou `Iterator.remove()`, nunca no for-each.
- `Optional` no retorno quando pode não haver resultado.
- Streams: fonte, operações intermediárias e uma operação final.

---

[← Aula 11](11-generics.md) · [Início](../README.md) · Próxima: [Aula 13: Java moderno →](13-java-moderno.md)
