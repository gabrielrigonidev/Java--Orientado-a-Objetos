# Aula 14: Princípios de design (SOLID e composição)

> **Objetivo:** reconhecer código difícil de mudar, aplicar os cinco princípios SOLID com exemplos pequenos de antes e depois, preferir composição a herança e refatorar com segurança usando testes.

| Pré-requisito | Duração sugerida | Código |
| --- | --- | --- |
| [Aula 13](13-java-moderno.md) | 2h | [exemplos](../exemplos/oop/m14_design_principles) · [exercícios](../exercicios/oop/m14_design_principles/exercise) · [testes](../testes/oop/m14_design_principles/exercise) |

---

## 1. A ideia central

Até aqui aprendemos as **ferramentas** da orientação a objetos. Esta aula é sobre **usá-las bem**. Código bom não é o que funciona hoje, é o que continua fácil de mudar amanhã. Dois termos resumem quase tudo:

- **Coesão alta:** cada classe cuida de uma coisa só, e tudo nela tem a ver com essa coisa.
- **Acoplamento baixo:** as classes dependem pouco umas das outras, e de preferência de interfaces.

SOLID são cinco princípios para chegar nisso. Não são leis: são perguntas para fazer quando o código começa a doer.

## 2. Os princípios

### S: Single Responsibility (responsabilidade única)

> Uma classe deve ter **um único motivo para mudar**.

`ReportServiceBefore` calcula o total, formata o texto e salva. Mudar o formato, a regra do cálculo ou o destino (disco, e-mail) mexe na mesma classe. Separando em `SalesCalculator`, `ReportFormatter` e `ReportStorage`, cada mudança fica num lugar só.

Sinal de alerta: o nome da classe precisa de "e" para ser descrito, ou ela tem `Manager`, `Helper` ou `Util` no nome e 800 linhas.

### O: Open/Closed (aberto/fechado)

> Aberto para extensão, fechado para modificação.

```java
// Antes: cada tipo novo = mais um else if
if (type.equals("VIP")) { ... } else if (type.equals("EMPLOYEE")) { ... }

// Depois (Strategy): comportamento novo = classe nova
interface DiscountPolicy { double discount(double amount); }
new Checkout(new PercentageDiscount(0.10));
new Checkout(amount -> Math.min(amount * 0.5, 200));   // Black Friday, sem tocar no Checkout
```

É o polimorfismo da aula 06 aplicado a regras de negócio.

### L: Liskov Substitution (substituição de Liskov)

> Um subtipo precisa funcionar em qualquer lugar onde o supertipo funciona, sem surpresas.

O clássico: `Square extends Rectangle`. Quem recebe um `Rectangle`, muda a largura para 5 e a altura para 4, espera área 20. Com um `Square`, dá 16. A herança compila, mas quebra a expectativa de quem usa. Sinais: subclasse que lança `UnsupportedOperationException` em método herdado, ou que precisa de `if (this instanceof ...)` na superclasse.

### I: Interface Segregation (segregação de interfaces)

> Ninguém deve depender de métodos que não usa.

`Worker` com `work()` e `eat()` obriga `Robot` a implementar `eat()` lançando exceção. Quebre em `Workable` e `Eater`. Interfaces pequenas são mais fáceis de implementar, de testar e de reutilizar.

### D: Dependency Inversion (inversão de dependência)

> Dependa de abstrações, não de implementações.

```java
// Antes: o serviço cria a dependência concreta. Não dá para testar sem banco.
private final MySqlOrderRepository repository = new MySqlOrderRepository();

// Depois: recebe uma interface pelo construtor
private final OrderRepository repository;
OrderService(OrderRepository repository) { this.repository = repository; }
```

É exatamente o que o Spring faz: seu `@Service` declara no construtor as interfaces de que precisa, e o framework entrega as implementações. Nos testes, você entrega *fakes*.

### Composição em vez de herança

`CountingSetInheritance extends HashSet` sobrescreve `add` e `addAll` para contar elementos. Como o `addAll` do `HashSet` chama `add()` por dentro, cada elemento é contado duas vezes. A subclasse depende de um detalhe interno de uma classe que ela não controla. A versão com composição guarda um `Set` como atributo e expõe só o que precisa.

Herde quando existe "é um" de verdade **e** você controla a superclasse. Nos outros casos, componha.

### Outros princípios curtos

- **Tell, don't ask:** em vez de `if (account.getBalance() >= x) account.setBalance(...)`, peça `account.withdraw(x)`. A regra mora no objeto (aula 03).
- **Lei de Deméter:** evite `order.getCustomer().getAddress().getCity()`. Cada ponto é um acoplamento a mais.
- **YAGNI:** não crie a interface, o parâmetro ou a camada "para quando precisar". Crie quando precisar.

### Refatorar com rede de segurança

Refatorar é mudar a estrutura **sem mudar o comportamento**. A única forma de ter certeza disso é ter testes rodando antes e depois. O exercício 14.1 faz assim: o teste compara o código novo com o legado para dezenas de combinações de entrada.

## 3. No código

| Arquivo | Princípio |
| --- | --- |
| [`SrpExample.java`](../exemplos/oop/m14_design_principles/SrpExample.java) | S: relatório separado em cálculo, formato e armazenamento |
| [`OcpExample.java`](../exemplos/oop/m14_design_principles/OcpExample.java) | O: `if/else` de desconto → Strategy |
| [`LspExample.java`](../exemplos/oop/m14_design_principles/LspExample.java) | L: quadrado e retângulo |
| [`IspExample.java`](../exemplos/oop/m14_design_principles/IspExample.java) | I: interface grande quebrada em duas |
| [`DipExample.java`](../exemplos/oop/m14_design_principles/DipExample.java) | D: injeção pelo construtor e repositório em memória |
| [`CompositionOverInheritance.java`](../exemplos/oop/m14_design_principles/CompositionOverInheritance.java) | O contador que conta em dobro ao herdar de `HashSet` |

Cada arquivo tem as versões **antes** e **depois** como classes internas, para comparar lado a lado.

## 4. Erros comuns

- **Aplicar SOLID em tudo, desde o primeiro minuto.** Cinco interfaces para um CRUD de duas telas é complexidade sem retorno. Os princípios resolvem dor real; espere a dor aparecer (o segundo `else if`, o teste impossível).
- **`new` de dependências dentro de serviços**, como `new EmailService()` dentro do `UserService`. Impossível testar sem mandar e-mail de verdade.
- **Injeção por atributo** (`@Autowired private UserRepository repo;`). Esconde as dependências e impede `final`. Prefira o construtor.
- **Classe "Deus"** que faz tudo do sistema.
- **Refatorar sem testes** e descobrir em produção que o frete grátis sumiu.

## 5. Exercícios

| # | Classes | O que fazer |
| --- | --- | --- |
| 14.1 | [`LegacyShippingCalculator`](../exercicios/oop/m14_design_principles/exercise/LegacyShippingCalculator.java) (pronto) → [`StandardShipping`](../exercicios/oop/m14_design_principles/exercise/StandardShipping.java), [`ExpressShipping`](../exercicios/oop/m14_design_principles/exercise/ExpressShipping.java), [`PickupShipping`](../exercicios/oop/m14_design_principles/exercise/PickupShipping.java) + [`ShippingCalculator`](../exercicios/oop/m14_design_principles/exercise/ShippingCalculator.java) | Refatorar o `if/else` de frete para Strategy, com os mesmos resultados do legado |
| 14.2 | [`UserService`](../exercicios/oop/m14_design_principles/exercise/UserService.java) | Serviço de cadastro que recebe repositório e envio de mensagem pelo construtor, testado com fakes |

```bash
./mvnw test -Dtest='oop/m14_design_principles/**'
```

Leia o [`UserServiceTest`](../testes/oop/m14_design_principles/exercise/UserServiceTest.java): os fakes são classes de dez linhas que implementam as interfaces. Isso só é possível porque `UserService` depende de interfaces (DIP).

**Desafio extra (sem teste):** pegue um exercício seu de uma aula anterior e procure uma violação de SOLID. Escreva em duas frases qual é e como corrigiria.

## 6. Perguntas para checar o entendimento

<details>
<summary>1. Como saber se uma classe tem mais de uma responsabilidade?</summary>

Pergunte quantos motivos diferentes fariam alguém mudá-la (regra de negócio, formato de saída, tecnologia de armazenamento...). Mais de um, provavelmente são responsabilidades diferentes.
</details>

<details>
<summary>2. Por que <code>Square extends Rectangle</code> viola Liskov se, na matemática, quadrado é retângulo?</summary>

Porque o comportamento esperado de um `Rectangle` mutável (mudar largura e altura de forma independente) não vale para o `Square`. O código que usa `Rectangle` deixa de funcionar quando recebe um `Square`.
</details>

<details>
<summary>3. Que vantagem o <code>UserService</code> ganha ao receber as dependências pelo construtor?</summary>

Fica testável com fakes, não depende de tecnologia específica (banco, provedor de e-mail) e deixa explícito, na assinatura, do que precisa para funcionar.
</details>

<details>
<summary>4. Por que o teste do exercício 14.1 compara com o código legado?</summary>

Para garantir que a refatoração não mudou o comportamento. O legado vira a especificação.
</details>

## 7. Roteiro para o professor (2h)

| Tempo | Atividade |
| --- | --- |
| 10 min | Coesão e acoplamento com exemplos da turma. |
| 40 min | Os cinco princípios, ~8 min cada, rodando o "antes" e o "depois" de cada arquivo. |
| 10 min | `CompositionOverInheritance`: turma prevê a contagem antes de rodar. |
| 50 min | Exercícios 14.1 e 14.2. |
| 10 min | Perguntas da seção 6. Ligar DIP à injeção por construtor do Spring. |

## Resumo

- Coesão alta e acoplamento baixo são o objetivo; SOLID é o caminho.
- **S** um motivo para mudar · **O** estender sem editar · **L** subtipos sem surpresa · **I** interfaces pequenas · **D** dependa de abstrações e receba pelo construtor.
- Prefira composição a herança.
- Refatore com testes rodando antes e depois.

---

[← Aula 13](13-java-moderno.md) · [Início](../README.md) · Próxima: [Aula 15: Projeto Banco Digital →](15-projeto-banco-digital.md)
