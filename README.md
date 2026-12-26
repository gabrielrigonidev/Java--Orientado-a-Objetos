# Orientação a Objetos em Java

[![CI](https://github.com/gabrielrigonidev/Java--Orientado-a-Objetos/actions/workflows/ci.yml/badge.svg)](https://github.com/gabrielrigonidev/Java--Orientado-a-Objetos/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-25-ED8B00?logo=openjdk&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-6-25A162?logo=junit5&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-wrapper-C71A36?logo=apachemaven&logoColor=white)

Curso completo de Programação Orientada a Objetos em Java: **15 aulas** com teoria, exemplos executáveis, exercícios corrigidos por testes automáticos e um projeto final.

Feito para estudar sozinho ou para dar aula. Explicações em português, código em inglês (como no mercado).

## Para quem é

- Quem já sabe o básico de programação (variáveis, `if`, laços, métodos) e quer aprender OO de verdade.
- Quem vai usar Java no back-end (Spring Boot) e quer entender o que está por trás de interfaces, injeção de dependência e generics.
- Professores e monitores procurando material pronto, com roteiro de aula e exercícios testados.

## Trilha

| Aula | Tema | Principais conceitos |
| --- | --- | --- |
| [01](aulas/01-classes-e-objetos.md) | Classes e objetos | classe, objeto, atributos, métodos, referências, `null` |
| [02](aulas/02-construtores-e-static.md) | Construtores e `static` | construtores, `this`, sobrecarga, membros estáticos, fábricas |
| [03](aulas/03-encapsulamento.md) | Encapsulamento | modificadores de acesso, invariantes, getters sem setters, cópias defensivas |
| [04](aulas/04-relacionamentos-entre-objetos.md) | Relacionamentos | associação, agregação, composição, dependência, UML |
| [05](aulas/05-heranca.md) | Herança | `extends`, `super`, `protected`, `@Override`, ordem dos construtores |
| [06](aulas/06-polimorfismo.md) | Polimorfismo | sobrescrita x sobrecarga, ligação dinâmica, fim da cascata de `instanceof` |
| [07](aulas/07-classes-abstratas.md) | Classes abstratas | `abstract`, template method, quando usar |
| [08](aulas/08-interfaces.md) | Interfaces | contratos, `default` e `static`, interface funcional, lambdas |
| [09](aulas/09-excecoes.md) | Exceções | checked x unchecked, exceções próprias, try-with-resources |
| [10](aulas/10-equals-hashcode-comparable.md) | Métodos de `Object` | `equals`, `hashCode`, `toString`, `Comparable`, `Comparator` |
| [11](aulas/11-generics.md) | Generics | classes e métodos genéricos, bounds, wildcards (PECS), type erasure |
| [12](aulas/12-colecoes-e-streams.md) | Coleções e streams | `List`, `Set`, `Map`, `Optional`, streams com objetos |
| [13](aulas/13-java-moderno.md) | Java moderno | `enum`, `record`, `sealed`, pattern matching, `var` |
| [14](aulas/14-principios-de-design.md) | Princípios de design | SOLID, composição x herança, refatoração com testes |
| [15](aulas/15-projeto-banco-digital.md) | Projeto final | Banco Digital juntando tudo, com desafios de extensão |

Cada aula traz: ideia central com analogia, conceitos, tabela dos exemplos, erros comuns, exercícios, perguntas com resposta e um roteiro de 2 horas para o professor.

## Como usar

**Requisitos:** JDK 25 e uma IDE (IntelliJ IDEA, VS Code com Extension Pack for Java ou Eclipse). Não precisa instalar Maven: o projeto traz o wrapper.

```bash
git clone https://github.com/gabrielrigonidev/Java--Orientado-a-Objetos.git
cd Java--Orientado-a-Objetos
./mvnw -q test-compile        # Windows: mvnw.cmd -q test-compile
```

Abra a pasta na IDE como projeto Maven.

**Rodar um exemplo** (direto pelo `java`, sem compilar antes):

```bash
java exemplos/oop/m01_classes_objects/PenDemo.java
```

Ou abra o arquivo na IDE e clique em *Run* no `main`.

**Fazer os exercícios:** complete os `TODO` das classes em `exercicios/` e rode os testes da aula:

```bash
./mvnw test -Dtest='oop/m03_encapsulation/**'
```

Vermelho é a lista do que falta. Quando tudo ficar verde, o exercício está pronto.

**Conferir as soluções:** o perfil `solucoes` roda os mesmos testes contra as respostas da pasta `solucoes/`.

```bash
./mvnw test -Psolucoes
```

> **Windows:** se os acentos aparecerem quebrados no terminal, rode `chcp 65001` antes ou use o terminal da IDE.

## Estrutura

```
aulas/        teoria de cada aula (Markdown)
exemplos/     código executável das aulas e o projeto final (oop.project.bank)
exercicios/   classes com TODO para o aluno completar
solucoes/     as mesmas classes resolvidas
testes/       testes JUnit dos exercícios e do projeto
docs/         guia do professor
```

Os pacotes seguem a aula: `oop.m05_inheritance` tem os exemplos da aula 05, `oop.m05_inheritance.exercise` tem os exercícios.

## Para professores

O [guia do professor](docs/guia-do-professor.md) traz o plano do curso, como preparar o laboratório, como funcionam os testes e as soluções, como criar exercícios novos, sugestão de avaliação e checklist de revisão de código.

## Origem do material

Os problemas e códigos foram baseados em matérias da faculdade e em outros materiais open-source.

---

Feito por [Gabriel Rigoni](https://github.com/gabrielrigonidev). Achou um erro ou tem uma sugestão? Abra uma issue.
