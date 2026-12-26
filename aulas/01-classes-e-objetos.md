# Aula 01: Classes e objetos

> **Objetivo:** entender a diferença entre classe e objeto, criar objetos com `new`, usar atributos e métodos, e saber o que uma variável de objeto realmente guarda.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| Lógica básica (variáveis, `if`, laços) | 2h | [exemplos](../exemplos/oop/m01_classes_objects) · [exercícios](../exercicios/oop/m01_classes_objects/exercise) · [testes](../testes/oop/m01_classes_objects/exercise) |

---

## 1. A ideia central

Programação orientada a objetos (POO) organiza o programa em torno de **coisas** do problema (conta, aluno, pedido) em vez de uma lista solta de funções. Cada coisa junta os **dados** que tem e as **ações** que sabe fazer.

- **Classe**: o molde. Diz quais características e comportamentos algo tem, sem valores concretos.
- **Objeto**: uma instância concreta criada a partir do molde, com valores próprios.

| Classe (molde) | Objetos (instâncias) |
| --- | --- |
| `Caneta`: cor, marca, escrever() | caneta azul da BIC, caneta vermelha da Faber-Castell |
| `Bolo`: sabor, cobertura, servir() | bolo de chocolate, bolo de cenoura |
| `Conta`: titular, saldo, depositar() | conta do Gabriel, conta do João |

A forma de bolo não é um bolo. Você não come a forma: come os bolos que saem dela. Do mesmo jeito, a classe `Pen` não escreve nada. Quem escreve são os objetos criados com `new Pen()`.

## 2. Conceitos

### Atributos e métodos

- **Atributos** guardam o **estado** do objeto (os dados). Ex.: `color`, `inkLevel`.
- **Métodos** são o **comportamento** (as ações). Ex.: `write()`, `cap()`.

```java
public class Pen {
    String color;          // atributo
    int inkLevel = 100;    // atributo com valor inicial
    boolean capped = true;

    void uncap() {         // método
        this.capped = false;
    }
}
```

### Criando objetos com `new`

```java
Pen bluePen = new Pen();   // cria um objeto e guarda a referência em bluePen
bluePen.color = "azul";    // acessa um atributo com o ponto
bluePen.uncap();           // chama um método com o ponto
```

`new` reserva memória para um objeto novo, inicializa os atributos e devolve uma **referência** para ele.

### `this`

Dentro de um método, `this` é o objeto que recebeu a chamada. Em `bluePen.uncap()`, o `this` dentro de `uncap()` é a `bluePen`. Ele é obrigatório quando um parâmetro tem o mesmo nome de um atributo (vamos ver muito isso nos construtores, aula 02) e opcional no resto.

### Anatomia de um método

```java
public   double   withdraw( double amount ) { ... }
//  ↑       ↑         ↑          ↑
// visibilidade  tipo de retorno  nome   parâmetros
```

- **Visibilidade**: quem pode chamar (`public`, `private`...). Aula 03.
- **Tipo de retorno**: o que o método devolve. `void` quando não devolve nada.
- **Nome**: um verbo em camelCase (`calculateTotal`, `isEmpty`).
- **Parâmetros**: os dados que o método precisa receber.

### Variáveis guardam referências

```java
Pen a = new Pen();
Pen b = a;          // NÃO cria outra caneta: b aponta para o mesmo objeto
b.color = "verde";  // a.color também é "verde"
```

- `==` entre objetos compara **referências** ("é o mesmo objeto?"), não o conteúdo. Comparar conteúdo é assunto da aula 10 (`equals`).
- Atributos não inicializados recebem valor padrão: `0` para números, `false` para `boolean`, `null` para objetos.
- `null` significa "nenhum objeto". Chamar método em `null` gera `NullPointerException`.

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`Pen.java`](../exemplos/oop/m01_classes_objects/Pen.java) | Classe com atributos, valores iniciais e métodos que usam o estado |
| [`PenDemo.java`](../exemplos/oop/m01_classes_objects/PenDemo.java) | Dois objetos do mesmo molde com estados independentes |
| [`ReferencesDemo.java`](../exemplos/oop/m01_classes_objects/ReferencesDemo.java) | Duas variáveis apontando para o mesmo objeto, `==`, valores padrão e `null` |

Para rodar um exemplo direto do terminal (Java 22+):

```bash
java exemplos/oop/m01_classes_objects/PenDemo.java
```

## 4. Erros comuns

- **Confundir classe com objeto.** "A classe `Conta` tem saldo 100" não faz sentido. Quem tem saldo é *uma* conta.
- **Achar que `b = a` copia o objeto.** Copia só a referência. Mudou por `b`, mudou para `a`.
- **Comparar objetos com `==`** esperando comparar o conteúdo.
- **Esquecer o `new`.** `Pen p;` declara a variável, mas não cria objeto nenhum.
- **Classe com nome de ação.** Classes são substantivos (`Order`, `Invoice`). Métodos são verbos (`cancel()`, `pay()`).

## 5. Exercícios

| # | Classe | O que fazer |
| --- | --- | --- |
| 1.1 | [`Rectangle`](../exercicios/oop/m01_classes_objects/exercise/Rectangle.java) | `area()`, `perimeter()` e `isSquare()` |
| 1.2 | [`Student`](../exercicios/oop/m01_classes_objects/exercise/Student.java) | `finalGrade()`, `passed()` e `missingPoints()` |

Cada método começa lançando `UnsupportedOperationException("TODO")`. Substitua pelo código certo e rode os testes da aula:

```bash
./mvnw test -Dtest='oop/m01_classes_objects/**'
```

Na IDE, clique com o botão direito na pasta `testes/oop/m01_classes_objects` e escolha *Run Tests*.

**Desafio extra (sem teste):** crie uma classe `Lamp` com `on`, `brightness` e os métodos `turnOn()`, `turnOff()` e `dim(int amount)`. Crie três lâmpadas no `main` e mostre que cada uma tem seu próprio estado.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Qual a diferença entre classe e objeto?</summary>

A classe é o molde: define atributos e métodos. O objeto é uma instância concreta, criada com `new`, com valores próprios nos atributos.
</details>

<details>
<summary>2. Depois de <code>Pen b = a; b.color = "verde";</code>, quanto vale <code>a.color</code>? Por quê?</summary>

`"verde"`. As duas variáveis guardam a referência para o mesmo objeto; só existe uma caneta.
</details>

<details>
<summary>3. O que acontece em <code>Pen p = null; p.write("oi");</code>?</summary>

`NullPointerException`: não existe objeto para receber a chamada.
</details>

<details>
<summary>4. Por que <code>missingPoints()</code> deve chamar <code>finalGrade()</code> em vez de somar as notas de novo?</summary>

Para a regra ficar em um lugar só. Se a forma de calcular a nota mudar (pesos, uma quarta nota), muda só `finalGrade()`.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 15 min | Analogias forma/bolo e caneta. Turma lista classes e objetos de um sistema que conhece (escola, mercado). |
| 25 min | Live coding do `Pen`: atributos, métodos, `new`, ponto. Rodar `PenDemo`. |
| 15 min | `ReferencesDemo`: desenhar no quadro as variáveis apontando para os objetos. |
| 50 min | Exercícios 1.1 e 1.2 com os testes. Mostrar como ler um teste vermelho. |
| 15 min | Perguntas da seção 6 e desafio extra para casa. |

## Resumo

- Classe é o molde; objeto é a instância criada com `new`.
- Atributos guardam estado; métodos definem comportamento.
- Variável de objeto guarda uma referência. `==` compara referências.
- `this` é o objeto que está executando o método.

---

[Início](../README.md) · Próxima: [Aula 02: Construtores e static →](02-construtores-e-static.md)
