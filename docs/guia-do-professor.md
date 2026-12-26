# Guia do professor

Como usar este repositório para dar um curso de Orientação a Objetos em Java.

## Formato do curso

- **15 encontros de 2 horas** (14 aulas + projeto). Uma por semana cabe em um semestre; três por semana viram um curso intensivo de cinco semanas.
- Cada aula em [`aulas/`](../aulas) segue a mesma estrutura:

| Seção | Para quê |
| --- | --- |
| 1. A ideia central | analogia e motivação para abrir a aula |
| 2. Conceitos | a teoria, com trechos de código curtos |
| 3. No código | tabela dos exemplos executáveis daquela aula |
| 4. Erros comuns | o que os alunos vão errar (bom para revisar exercícios) |
| 5. Exercícios | enunciados, com testes automáticos |
| 6. Perguntas | checagem de entendimento, com respostas escondidas em `<details>` |
| 7. Roteiro | divisão sugerida dos 120 minutos |

Ritmo padrão de uma aula: **revisão (10 min) → teoria com analogia (20 min) → live coding dos exemplos (30 min) → exercícios com testes (45 min) → perguntas (15 min)**.

## Preparando o ambiente da turma

| Item | Versão |
| --- | --- |
| JDK | 25 (qualquer distribuição: Temurin, Corretto, Oracle) |
| IDE | IntelliJ IDEA Community, VS Code com Extension Pack for Java, ou Eclipse |
| Maven | não precisa instalar: o projeto traz o wrapper (`./mvnw`) |

Teste antes da primeira aula, em uma máquina do laboratório:

```bash
./mvnw -q test-compile            # tudo compila
./mvnw test -Psolucoes            # todas as soluções passam
java exemplos/oop/m01_classes_objects/PenDemo.java
```

**Acentos no terminal do Windows:** se a saída mostrar `N�o` em vez de `Não`, rode `chcp 65001` antes ou use o terminal da IDE.

**Laboratório com Java mais antigo:**

| Versão | O que muda |
| --- | --- |
| 21 | Troque `maven.compiler.release` para `21` no `pom.xml`. Tudo compila. Só `java Arquivo.java` com várias classes (Java 22+) e o `void main()` mostrado na aula 13 (Java 25) deixam de funcionar; rode os exemplos pela IDE |
| 17 | Aula 13 (`sealed` com `switch` de patterns) e alguns `switch` dos exemplos não compilam. Recomendo atualizar o JDK |

## Como os exercícios funcionam

```
exercicios/   classes com TODO, que o aluno completa
testes/       testes JUnit que dizem se está certo
solucoes/     as mesmas classes resolvidas (não compiladas por padrão)
```

- No modo normal, o Maven compila `exemplos/` + `exercicios/`. Os testes de uma aula não resolvida falham com `UnsupportedOperationException: TODO`. Isso é esperado.
- O aluno roda só os testes da aula em que está:

```bash
./mvnw test -Dtest='oop/m03_encapsulation/**'
```

- Com o perfil `solucoes`, o Maven troca a pasta `exercicios/` por `solucoes/` e roda **os mesmos testes** contra as respostas:

```bash
./mvnw test -Psolucoes
```

O GitHub Actions faz isso a cada push ([`.github/workflows/ci.yml`](../.github/workflows/ci.yml)). Se você mudar um exercício, a CI avisa quando solução e teste deixam de bater.

### Ensinando a ler um teste

Na primeira aula, vale gastar 10 minutos mostrando:

1. O nome do teste (`@DisplayName`) é a regra em português.
2. `assertEquals(esperado, obtido)`: a ordem importa para ler a mensagem de erro.
3. `assertThrows(Tipo.class, () -> ...)`: "este código deveria lançar esta exceção".
4. Vermelho não é fracasso: é a lista do que falta fazer.

### Soluções e a turma

`solucoes/` está no repositório para estudo individual e para o professor. Em turma, combine:

- Abrir a solução **depois** de passar nos testes, para comparar estilos.
- Se for avaliar com os mesmos exercícios, use um fork privado sem `solucoes/` ou crie exercícios novos a partir dos desafios extras.

## Criando um exercício novo

1. Escreva a classe resolvida em `solucoes/oop/mNN_.../exercise/`.
2. Escreva os testes em `testes/oop/mNN_.../exercise/` e rode `./mvnw test -Psolucoes`.
3. Copie a classe para `exercicios/` e troque cada corpo de método por `throw new UnsupportedOperationException("TODO: ...")`. Mantenha assinaturas, atributos e Javadoc com as regras.
4. Rode `./mvnw -q test-compile` para garantir que o stub compila.
5. Classes de apoio que o aluno não precisa escrever ficam idênticas nas duas pastas.

## Avaliação

Sugestão de composição de nota:

| Peso | Instrumento |
| --- | --- |
| 30% | Exercícios das aulas (testes passando + revisão de código) |
| 20% | Perguntas da seção 6, oral ou em formulário |
| 50% | Projeto final: dois desafios da aula 15 ou um dos "outros projetos", com testes |

**Checklist de revisão de código** (vale para exercícios e projeto):

- [ ] Atributos `private`; sem setter onde não faz sentido (aula 03)
- [ ] Validação na própria classe, não no `main` (aula 03)
- [ ] Coleções internas não vazam pelo getter (aula 03)
- [ ] `@Override` em toda sobrescrita (aula 05)
- [ ] Sem cascata de `instanceof` para decidir comportamento (aula 06)
- [ ] Variáveis e parâmetros com o tipo da interface (aula 08)
- [ ] Nenhuma exceção engolida; exceções com mensagem (aula 09)
- [ ] `equals` e `hashCode` juntos (aula 10)
- [ ] Nomes: classes substantivos, métodos verbos, constantes em MAIÚSCULAS
- [ ] Métodos curtos, uma responsabilidade por classe (aula 14)

## Dicas de sala

- **Desenhe no quadro** objetos como caixas e variáveis como setas. Metade das dúvidas das aulas 01, 03 e 06 some com o desenho.
- **Peça previsões antes de rodar** (`ReferencesDemo`, `OverloadVsOverrideDemo`, `CompositionOverInheritance`). Errar a previsão fixa o conceito.
- **Use os erros comuns de propósito:** escreva o código errado, rode, e deixe a turma achar o problema.
- **Pareamento** nos exercícios: um digita, o outro lê o teste; trocam a cada exercício.
- **Ponte com o mercado:** as aulas 08, 11 e 14 se ligam direto ao Spring (interfaces, `JpaRepository<T, ID>`, injeção por construtor). Vale citar para quem quer back-end.
