# Aula 06: Polimorfismo

> **Objetivo:** escrever código que trabalha com o supertipo e deixa cada objeto responder do seu jeito, entender upcasting, downcasting e `instanceof`, e diferenciar o que é decidido na compilação do que é decidido na execução.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 05](05-heranca.md) | 2h | [exemplos](../exemplos/oop/m06_polymorphism) · [exercícios](../exercicios/oop/m06_polymorphism/exercise) · [testes](../testes/oop/m06_polymorphism/exercise) |

---

## 1. A ideia central

"Polimorfismo" quer dizer "muitas formas". Uma mesma chamada, `content.xp()`, executa código diferente dependendo de **qual objeto** está do outro lado. Um curso calcula pela carga horária; uma mentoria tem valor fixo.

Quem chama não precisa saber o tipo exato. É isso que permite acrescentar um tipo novo sem mexer no código que já existe.

## 2. Conceitos

### Tipo da variável x tipo do objeto

```java
Content c = new Course("Java", 8);
//  ↑               ↑
// tipo da variável   tipo do objeto
```

| | Decide | Quando |
| --- | --- | --- |
| Tipo da **variável** | quais métodos você pode **chamar** | compilação |
| Tipo do **objeto** | qual versão do método **roda** | execução |

`c.xp()` compila porque `Content` tem `xp()`. Na execução, roda o `xp()` de `Course`. Isso se chama **despacho dinâmico**.

### Upcasting e downcasting

- **Upcasting** (subclasse → superclasse) é automático e sempre seguro: `Content c = new Course(...)`.
- **Downcasting** (superclasse → subclasse) precisa de cast e pode falhar na execução com `ClassCastException`.

```java
if (career instanceof Mentorship m) {   // pattern matching (Java 16+)
    System.out.println(m.getMentor());  // m já é Mentorship aqui dentro
}
```

### Listas do supertipo

```java
private final List<Content> completed = new ArrayList<>();

public double totalXp() {
    double total = 0;
    for (Content content : completed) {
        total += content.xp();          // cada objeto responde do seu jeito
    }
    return total;
}
```

`Developer` não conhece `Course` nem `Mentorship`. Se amanhã surgir `Workshop extends Content`, `totalXp()` funciona sem mudança.

### Sobrecarga x sobrescrita, de novo

```java
Object text = "sou uma String";
printer.print(text);   // chama print(Object), não print(String)!
```

Sobrecarga é escolhida pelo **tipo da variável**, na compilação. Sobrescrita é escolhida pelo **tipo do objeto**, na execução. Rode [`OverloadVsOverrideDemo`](../exemplos/oop/m06_polymorphism/OverloadVsOverrideDemo.java).

### O cheiro da cascata de `instanceof`

```java
if (t instanceof OnlineTraining online) {
    return "Online: " + online.link;
} else if (t instanceof InPersonTraining inPerson) {
    return "Sala " + inPerson.room;
}
```

Cada tipo novo obriga a achar e alterar todos os `if` parecidos do sistema. Quase sempre a correção é **mover o comportamento para dentro das classes** (`t.where()`) e deixar o polimorfismo escolher.

`instanceof` não é proibido. Ele faz sentido quando você não controla as classes (tipos de uma biblioteca) ou com `sealed` + `switch`, que o compilador confere (aula 13).

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`Content.java`](../exemplos/oop/m06_polymorphism/Content.java) · [`Course.java`](../exemplos/oop/m06_polymorphism/Course.java) · [`Mentorship.java`](../exemplos/oop/m06_polymorphism/Mentorship.java) | Hierarquia com `xp()` sobrescrito |
| [`Developer.java`](../exemplos/oop/m06_polymorphism/Developer.java) | Lista do supertipo e `totalXp()` polimórfico |
| [`PolymorphismDemo.java`](../exemplos/oop/m06_polymorphism/PolymorphismDemo.java) | Upcasting, despacho dinâmico, pattern matching e `ClassCastException` |
| [`OverloadVsOverrideDemo.java`](../exemplos/oop/m06_polymorphism/OverloadVsOverrideDemo.java) | A pegadinha: compilação x execução |
| [`InstanceofChainSmell.java`](../exemplos/oop/m06_polymorphism/InstanceofChainSmell.java) | Antes e depois da cascata de `instanceof` |

## 4. Erros comuns

- **Cascata de `if/instanceof`** para decidir comportamento, por exemplo para salvar "cada tipo de treinamento de um jeito".
- **Downcast sem conferir** e `ClassCastException` em produção.
- **Esperar que a sobrecarga olhe o objeto.** Ela olha a variável.
- **Variável do tipo mais específico sem necessidade.** `ArrayList<Content> list = new ArrayList<>()` amarra o código à implementação. Prefira `List<Content>` (aula 08).
- **Chamar método que só existe na subclasse** por uma variável do supertipo: não compila. Ou o método sobe para a superclasse, ou o código precisa mesmo do tipo específico.

## 5. Exercícios

| # | Classes | O que fazer |
| --- | --- | --- |
| 6.1 | [`Notification`](../exercicios/oop/m06_polymorphism/exercise/Notification.java) → [`EmailNotification`](../exercicios/oop/m06_polymorphism/exercise/EmailNotification.java), [`SmsNotification`](../exercicios/oop/m06_polymorphism/exercise/SmsNotification.java) + [`NotificationService`](../exercicios/oop/m06_polymorphism/exercise/NotificationService.java) | Cada tipo formata do seu jeito. O serviço envia qualquer um, sem `instanceof` |

```bash
./mvnw test -Dtest='oop/m06_polymorphism/**'
```

O teste cria um `PushNotification` que o seu `NotificationService` nunca viu. Se ele funcionar sem mudança no serviço, você usou polimorfismo de verdade.

**Desafio extra (sem teste):** acrescente `Workshop extends Content` no exemplo, com XP pela quantidade de participantes, e veja `Developer.totalXp()` funcionar sem tocar nele.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Em <code>Content c = new Course("Java", 8);</code>, qual <code>xp()</code> roda em <code>c.xp()</code>?</summary>

O de `Course`. O método que roda é escolhido pelo tipo do objeto, na execução.
</details>

<details>
<summary>2. Por que <code>c.getHours()</code> não compila, se o objeto é um <code>Course</code>?</summary>

Porque o compilador só conhece o tipo da variável (`Content`), e `Content` não tem esse método.
</details>

<details>
<summary>3. O que imprime <code>printer.print(text)</code> quando <code>text</code> é <code>Object</code> mas guarda uma String?</summary>

`print(Object)`. Sobrecarga é escolhida pelo tipo declarado da variável.
</details>

<details>
<summary>4. Qual o problema de uma cascata de <code>instanceof</code>?</summary>

Cada novo tipo exige mudar todos esses trechos, e é fácil esquecer um. O comportamento deveria estar dentro de cada classe.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 10 min | Revisão: o teste "describe() usa o salary() sobrescrito" da aula 05. Por que funcionou? |
| 25 min | Trilha de estudos: `Content`, `Course`, `Mentorship`, `Developer.totalXp()`. Criar um tipo novo ao vivo. |
| 15 min | Upcasting, downcasting, `instanceof` com pattern matching, `ClassCastException`. |
| 10 min | `OverloadVsOverrideDemo`: turma tenta adivinhar a saída antes de rodar. |
| 10 min | `InstanceofChainSmell`: antes e depois. |
| 40 min | Exercício 6.1. |
| 10 min | Perguntas da seção 6. |

## Resumo

- O tipo da variável decide o que pode ser chamado; o tipo do objeto decide o que roda.
- Upcasting é automático; downcasting precisa de `instanceof` para ser seguro.
- Trabalhe com o supertipo e deixe cada objeto responder. Tipos novos entram sem mexer no código existente.
- Sobrecarga é decidida na compilação; sobrescrita, na execução.

---

[← Aula 05](05-heranca.md) · [Início](../README.md) · Próxima: [Aula 07: Classes abstratas →](07-classes-abstratas.md)
