# Aula 05: Herança

> **Objetivo:** reaproveitar e especializar comportamento com `extends`, entender `super`, `protected`, sobrescrita e a classe `Object`, e saber quando herança **não** é a ferramenta certa.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 04](04-relacionamentos-entre-objetos.md) | 2h | [exemplos](../exemplos/oop/m05_inheritance) · [exercícios](../exercicios/oop/m05_inheritance/exercise) · [testes](../testes/oop/m05_inheritance/exercise) |

---

## 1. A ideia central

Carro, moto e caminhão têm placa, marca, modelo, ligam e desligam. Copiar isso em três classes significa corrigir três vezes cada bug. Com herança, o que é comum fica na **superclasse** `Vehicle` e cada **subclasse** acrescenta ou muda só o que é dela.

O teste para saber se herança faz sentido é a frase **"é um"**: um carro *é um* veículo. Um motor *não é um* carro (o carro *tem* um motor: composição, aula 04).

## 2. Conceitos

### `extends` e o que é herdado

```java
public class Car extends Vehicle {
    private final int doors;

    public Car(String plate, String brand, String model, int doors) {
        super(plate, brand, model);   // monta a parte Vehicle do objeto
        this.doors = doors;
    }
}
```

- A subclasse herda atributos e métodos **não private** e pode usá-los como se fossem dela.
- Atributos `private` da superclasse existem dentro do objeto, mas a subclasse só os acessa por métodos (`getModel()`).
- Construtores **não** são herdados.
- Java tem herança **simples**: uma classe estende uma só.

### `super(...)` e a ordem de construção

- Todo construtor chama um construtor da superclasse **na primeira linha**. Se você não escreve, o Java coloca `super()` sem argumentos.
- Se a superclasse não tem construtor sem parâmetros, `super(...)` com argumentos é **obrigatório**, ou não compila.
- A construção vai de cima para baixo: `Object` → `Vehicle` → `Car` ([`ConstructorOrderDemo`](../exemplos/oop/m05_inheritance/ConstructorOrderDemo.java)).

### Sobrescrita (override)

A subclasse redefine um método herdado, com **a mesma assinatura**:

```java
@Override
public void start() {
    System.out.println("Verificando o descanso lateral...");
    super.start();     // reaproveita a versão da superclasse
}
```

- `@Override` não é obrigatório, mas **use sempre**: se a assinatura não bater (erro de digitação, parâmetro diferente), o compilador avisa.
- A sobrescrita não pode reduzir a visibilidade (`public` na superclasse não vira `private` na subclasse).

| | Sobrecarga (aula 02) | Sobrescrita |
| --- | --- | --- |
| Onde | mesma classe | subclasse |
| Assinatura | parâmetros diferentes | igual |
| Decidida em | compilação | execução (aula 06) |

### `protected`

Visível para subclasses (mesmo em outro pacote) e para o mesmo pacote. Bom para **métodos** auxiliares pensados para subclasses, como `basicInfo()`. Para atributos, prefira `private` com getter: `protected` em atributo deixa qualquer subclasse quebrar as regras da superclasse.

### `Object`: a raiz de tudo

Toda classe estende `Object`, mesmo sem escrever `extends`. Por isso todo objeto tem `toString()`, `equals()` e `hashCode()`. `System.out.println(car)` chama `car.toString()`. Sem sobrescrever, imprime algo como `Car@1b6d3586`. `equals` e `hashCode` são a aula 10.

### `final` em classes e métodos

- `final class` não pode ser estendida (`String` é assim).
- `final` em método impede sobrescrita.

### Quando não usar herança

- Só para reaproveitar código sem relação "é um". Ex.: `Stack extends Vector` na biblioteca do Java é considerado um erro histórico: a pilha herdou métodos que permitem mexer no meio dela.
- Quando a subclasse precisa **desligar** comportamento da superclasse (lançar erro em método herdado). É sinal de hierarquia errada (aula 14, Liskov).
- Hierarquias fundas (5 níveis) ficam difíceis de entender. Prefira composição.

## 3. No código

| Arquivo | O que mostra |
| --- | --- |
| [`Vehicle.java`](../exemplos/oop/m05_inheritance/Vehicle.java) | Superclasse com atributos `private`, método `protected` e `toString()` sobrescrito |
| [`Car.java`](../exemplos/oop/m05_inheritance/Car.java) · [`Motorcycle.java`](../exemplos/oop/m05_inheritance/Motorcycle.java) · [`Truck.java`](../exemplos/oop/m05_inheritance/Truck.java) | `super(...)`, sobrescrita com e sem `super.start()`, métodos próprios |
| [`ConstructorOrderDemo.java`](../exemplos/oop/m05_inheritance/ConstructorOrderDemo.java) | Ordem de execução dos construtores |
| [`SwappedArgumentsBug.java`](../exemplos/oop/m05_inheritance/SwappedArgumentsBug.java) | Um bug que o compilador não pega: argumentos trocados no `super(...)` |
| [`InheritanceDemo.java`](../exemplos/oop/m05_inheritance/InheritanceDemo.java) | Tudo junto |

```mermaid
classDiagram
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck
    class Vehicle {
        -String plate
        -String brand
        -String model
        +start()
        +stop()
        #basicInfo() String
    }
    class Motorcycle {
        +wheelie()
        +start()
    }
    class Truck {
        +attachTrailer()
    }
```

## 4. Erros comuns

- **Argumentos trocados no `super(...)`.** A subclasse chama `super(plate, model, brand)`, mas `Vehicle` espera `(plate, brand, model)`. Todos são `String`, então compila, e todo objeto nasce com marca e modelo trocados. [`SwappedArgumentsBug`](../exemplos/oop/m05_inheritance/SwappedArgumentsBug.java) reproduz. Testes pegam esse tipo de erro: o `EmployeeTest` deste módulo confere os campos um por um.
- **Esquecer `@Override`** e criar sem querer um método novo (`tostring()`, `start(int)`).
- **Herdar para reaproveitar código** sem relação "é um".
- **Atributo `protected`** que a subclasse altera sem passar pelas validações.
- **Subclasse vazia.** `CheckingAccount` e `SavingsAccount` que só repassam o construtor não acrescentam nada. Se a subclasse não muda nem acrescenta comportamento, talvez nem precise existir (a aula 07 corrige isso).

## 5. Exercícios

| # | Classes | O que fazer |
| --- | --- | --- |
| 5.1 | [`Employee`](../exercicios/oop/m05_inheritance/exercise/Employee.java) → [`Manager`](../exercicios/oop/m05_inheritance/exercise/Manager.java), [`SalesPerson`](../exercicios/oop/m05_inheritance/exercise/SalesPerson.java) | Salário base, gerente com bônus, vendedor com comissão, usando `super(...)` e `super.salary()` |

```bash
./mvnw test -Dtest='oop/m05_inheritance/**'
```

Repare no teste *"describe() herdado já usa o salary() sobrescrito"*: `Manager` não reescreve `describe()`, mas a descrição mostra o salário com bônus. Isso já é polimorfismo, o assunto da próxima aula.

**Desafio extra (sem teste):** crie `Intern extends Employee` cujo salário é metade do base, e imprima `describe()` dos quatro tipos.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Por que <code>Manager</code> não compila sem <code>super(name, baseSalary)</code>?</summary>

Sem chamada explícita, o Java insere `super()`. `Employee` não tem construtor sem parâmetros, então não existe o que chamar.
</details>

<details>
<summary>2. A subclasse consegue ler um atributo <code>private</code> da superclasse direto?</summary>

Não. O atributo existe no objeto, mas só é acessível por métodos da superclasse (getters, métodos `protected`).
</details>

<details>
<summary>3. Qual a diferença entre sobrecarga e sobrescrita?</summary>

Sobrecarga: mesmo nome, parâmetros diferentes, na mesma classe, decidida na compilação. Sobrescrita: mesma assinatura, na subclasse, decidida na execução.
</details>

<details>
<summary>4. "Quadrado é um retângulo" na matemática. Faz sentido <code>Square extends Rectangle</code> se o retângulo tem <code>setWidth</code> e <code>setHeight</code>?</summary>

Não. Um quadrado precisaria mudar os dois lados juntos, e o código que espera um `Rectangle` (muda só a largura e confere a área) quebraria. A aula 14 (Liskov) volta nesse exemplo.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 10 min | Mostrar três classes de veículo copiadas e coladas. Perguntar o que acontece quando surge um bug na placa. |
| 25 min | Refatorar ao vivo para `Vehicle` + subclasses. `super(...)`, `@Override`, `super.start()`. |
| 10 min | `ConstructorOrderDemo` e `SwappedArgumentsBug`. |
| 10 min | Quando não usar herança: "é um" x "tem um", `Stack extends Vector`. |
| 50 min | Exercício 5.1. |
| 15 min | Perguntas da seção 6; deixar a pergunta 4 em aberto para a aula 14. |

## Resumo

- `extends` cria uma relação "é um". A subclasse herda o que não é `private` e pode sobrescrever métodos.
- `super(...)` monta a parte da superclasse e vem primeiro. `super.metodo()` reaproveita a versão de cima.
- Use sempre `@Override`. Prefira `private` + getter a atributos `protected`.
- Toda classe herda de `Object`.
- Na dúvida entre herança e composição, prefira composição.

---

[← Aula 04](04-relacionamentos-entre-objetos.md) · [Início](../README.md) · Próxima: [Aula 06: Polimorfismo →](06-polimorfismo.md)
