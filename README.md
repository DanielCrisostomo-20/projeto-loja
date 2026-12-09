# Projeto Loja – Testes Automatizados e Cobertura de Código

**Instituto Federal do Piauí – IFPI**  
**Campus:** Corrente  
**Curso:** Tecnologia em Análise e Desenvolvimento de Sistemas  
**Turma:** ADS MIV – Noite  
**Disciplina:** Engenharia de Software III – Testes de Software  
**Professor:** Misael Costa Júnior  
**Aluno:** Daniel Souza Crisostomo

---

## 1. Introdução

Este projeto foi desenvolvido como atividade prática da disciplina de Engenharia de Software III, com o objetivo de avaliar o funcionamento de uma aplicação de loja virtual por meio de testes automatizados.

A atividade utiliza JUnit 5 para a implementação dos testes e JaCoCo para analisar a cobertura do código.

O projeto possui uma classe chamada `LojaService`, responsável por realizar operações relacionadas a descontos, cálculo de frete, validação de cupons e autorização de compras.

Durante a atividade, foram criados 24 casos de teste para verificar se os métodos atendem às regras estabelecidas.

**Observação:** o código original de produção foi preservado, sem alterações, conforme a orientação de não corrigir a implementação durante a investigação.

## 2. Tecnologias utilizadas

- Java 25.
- Maven 3.9.11.
- JUnit 5.
- JaCoCo.
- IntelliJ IDEA.
- Git e GitHub.

## 3. Estrutura do projeto

```text
projeto-loja/
│
├── pom.xml
├── .gitignore
│
└── src/
    ├── main/
    │   └── java/
    │       └── br/
    │           └── edu/
    │               └── ifpi/
    │                   └── LojaService.java
    │
    └── test/
        └── java/
            └── br/
                └── edu/
                    └── ifpi/
                        └── LojaServiceTest.java
```

## 4. Implementação dos testes

Os testes foram desenvolvidos utilizando o padrão AAA (Arrange, Act, Assert):

- **Arrange:** preparação dos dados e objetos necessários.
- **Act:** execução do método que será testado.
- **Assert:** comparação entre o resultado esperado e o resultado obtido.

Para valores do tipo `double`, foi utilizada uma tolerância de `0.0001`, conforme solicitado na atividade.

Foram implementados 24 testes, distribuídos entre as quatro questões.

---

## 5. Questão 01 – Cálculo de desconto

O método `calcularDesconto(double valor)` recebe o valor de uma compra e retorna o desconto em reais.

### Regras esperadas

| Valor da compra | Desconto |
|---|---:|
| Abaixo de R$ 100,00 | 0% |
| De R$ 100,00 até R$ 199,99 | 5% |
| A partir de R$ 200,00 | 10% |

### Casos de teste

| ID | Entrada | Resultado esperado | Resultado observado |
|---|---:|---:|---|
| T01 | R$ 99,99 | R$ 0,00 | Passou |
| T02 | R$ 100,00 | R$ 5,00 | Passou |
| T03 | R$ 100,01 | R$ 5,0005 | Passou |
| T04 | R$ 199,99 | R$ 9,9995 | Passou |
| T05 | R$ 200,00 | R$ 20,00 | Falhou: R$ 10,00 |
| T06 | R$ 200,01 | R$ 20,001 | Passou |

### Técnica utilizada

Foi utilizado o particionamento em classes de equivalência e a análise de valores-limite.

Foram escolhidos valores abaixo, no limite e acima de R$ 100,00 e R$ 200,00 para verificar o comportamento do método.

### Divergência encontrada

Na compra de R$ 200,00, o resultado esperado era R$ 20,00, mas o método retornou R$ 10,00.

Isso demonstra uma divergência na condição utilizada para identificar compras a partir de R$ 200,00.

---

## 6. Questão 02 – Cálculo de frete

O método `calcularFrete(double valor, boolean clientePremium)` calcula o valor do frete de acordo com o valor da compra e a categoria do cliente.

### Regras esperadas

| Condição | Frete |
|---|---:|
| Compra a partir de R$ 300,00 | Gratuito |
| Abaixo de R$ 300,00 e cliente premium | R$ 10,00 |
| Abaixo de R$ 300,00 e cliente comum | R$ 20,00 |

### Casos de teste

| ID | Valor | Cliente premium | Esperado | Observado |
|---|---:|---|---:|---|
| T07 | R$ 299,99 | Sim | R$ 10,00 | Passou |
| T08 | R$ 299,99 | Não | R$ 20,00 | Passou |
| T09 | R$ 300,00 | Sim | R$ 0,00 | Passou |
| T10 | R$ 300,00 | Não | R$ 0,00 | Passou |
| T11 | R$ 300,01 | Não | R$ 0,00 | Passou |

### Técnica utilizada

Foram utilizados testes de condições e valores próximos ao limite de R$ 300,00.

Os testes verificaram as possibilidades de cliente premium, cliente comum e frete gratuito.

### Resultado

Todos os cinco testes passaram, demonstrando que os resultados observados estavam de acordo com as regras esperadas para os casos avaliados.

---

## 7. Questão 03 – Validação de cupom

O método `validarCupom(String codigo, double valor, boolean expirado)` verifica se um cupom pode ser utilizado em uma compra.

### Regras esperadas

O cupom somente deve ser aceito quando:

1. O código for exatamente `PROMO10`, respeitando letras maiúsculas e minúsculas.
2. O valor da compra for igual ou superior a R$ 100,00.
3. O cupom não estiver expirado.

### Casos de teste

| ID | Código | Valor | Expirado | Esperado | Observado |
|---|---|---:|---|---|---|
| T12 | PROMO10 | R$ 100,00 | Não | true | Passou |
| T13 | ERRADO | R$ 100,00 | Não | false | Passou |
| T14 | promo10 | R$ 100,00 | Não | false | Falhou: true |
| T15 | PROMO10 | R$ 99,99 | Não | false | Passou |
| T16 | PROMO10 | R$ 100,00 | Sim | false | Passou |

### Técnica utilizada

Foi realizado o particionamento das condições, verificando:

- Código correto e incorreto.
- Valor mínimo atingido e não atingido.
- Cupom válido e expirado.

### Divergência encontrada

O teste T14 utilizou o código `promo10`, com todas as demais condições válidas.

O resultado esperado era `false`, pois o código deveria ser sensível a maiúsculas e minúsculas. Entretanto, o método retornou `true`.

Isso demonstra uma divergência entre a regra especificada e o comportamento da implementação.

### Curto-circuito

O curto-circuito acontece quando uma expressão lógica deixa de avaliar as condições seguintes porque o resultado já pode ser determinado.

Por exemplo, no operador `&&` (E), quando uma condição é falsa, as condições seguintes não precisam ser avaliadas.

Por isso, é importante criar diferentes casos de teste para verificar cada condição individualmente.

---

## 8. Questão 04 – Autorização de compra

O método `autorizarCompra(boolean autenticado, boolean estoqueDisponivel, boolean pagamentoAprovado)` verifica se uma compra pode ser autorizada.

### Regras esperadas

Uma compra somente pode ser autorizada quando as três condições forem verdadeiras:

- Cliente autenticado.
- Produto disponível em estoque.
- Pagamento aprovado.

Se qualquer uma dessas condições não for atendida, o resultado deverá ser `false`.

### Tabela de decisão

Como existem três condições booleanas, temos:

2³ = 8 combinações possíveis.

| ID | Autenticado | Estoque disponível | Pagamento aprovado | Esperado | Observado |
|---|---|---|---|---|---|
| T17 | Sim | Sim | Sim | true | Passou |
| T18 | Sim | Sim | Não | false | Falhou: true |
| T19 | Sim | Não | Sim | false | Falhou: true |
| T20 | Sim | Não | Não | false | Passou |
| T21 | Não | Sim | Sim | false | Passou |
| T22 | Não | Sim | Não | false | Passou |
| T23 | Não | Não | Sim | false | Passou |
| T24 | Não | Não | Não | false | Passou |

### Técnica utilizada

Foi utilizada a técnica de tabela de decisão, testando todas as oito combinações possíveis das três condições.

### Divergências encontradas

Foram identificadas duas divergências:

- **T18:** cliente autenticado, produto disponível e pagamento não aprovado. Esperado: `false`. Obtido: `true`.
- **T19:** cliente autenticado, produto indisponível e pagamento aprovado. Esperado: `false`. Obtido: `true`.

Esses resultados demonstram que a implementação permite autorizar compras mesmo quando uma das condições obrigatórias não é atendida.

### Quantidade de casos e cobertura de ramos

A tabela de decisão possui oito combinações possíveis.

A cobertura de ramos pode exigir menos casos do que a tabela completa. Entretanto, foram implementados os oito testes para verificar todas as combinações solicitadas na atividade.

---

## 9. Resultado geral dos testes

Após a implementação dos testes, foi executado o comando:

```bash
mvn test
```

O resultado foi:

- Total de testes: 24.
- Testes aprovados: 20.
- Testes com falha: 4.
- Erros: 0.
- Testes ignorados: 0.

### Resumo por questão

| Questão | Testes | Aprovados | Falhas |
|---|---:|---:|---:|
| 1 – Desconto | 6 | 5 | 1 |
| 2 – Frete | 5 | 5 | 0 |
| 3 – Cupom | 5 | 4 | 1 |
| 4 – Autorização | 8 | 6 | 2 |
| **Total** | **24** | **20** | **4** |

O Maven apresentou `BUILD FAILURE` devido às quatro falhas identificadas.

Essas falhas foram mantidas e registradas, pois o código original não deveria ser corrigido sem autorização do professor.

---

## 10. Cobertura de código – JaCoCo

O JaCoCo foi utilizado para analisar a cobertura de instruções e ramos do projeto.

O relatório foi gerado utilizando o comando:

```bash
mvn clean verify "-Dmaven.test.failure.ignore=true"
```

A opção `maven.test.failure.ignore=true` permite que o processo continue mesmo quando existem testes com falhas.

### Resultados obtidos

| Medição | Instruções | Ramos |
|---|---:|---:|
| Antes dos novos testes | 0% | 0% |
| Depois dos novos testes | 100% | 100% |

Após a implementação dos 24 testes, o relatório apresentou:

- Instruções: 57 de 57 (100%).
- Ramos: 20 de 20 (100%).

### Cobertura por método

| Método | Instruções | Ramos |
|---|---:|---:|
| calcularDesconto | 100% | 100% |
| calcularFrete | 100% | 100% |
| validarCupom | 100% | 100% |
| autorizarCompra | 100% | 100% |
| Construtor | 100% | N/A |

O relatório HTML pode ser encontrado em:

```text
target/site/jacoco/index.html
```

---

## 11. Análise final

### Atingir 100% de cobertura garante que o código esteja correto?

Não. A cobertura de código indica que as instruções e os ramos foram executados durante os testes, mas não garante que os resultados estejam de acordo com os requisitos.

Nesta atividade, mesmo atingindo 100% de cobertura de instruções e ramos, quatro testes apresentaram falhas.

Um exemplo é o método de desconto: para uma compra de R$ 200,00, o resultado esperado era R$ 20,00, mas a implementação retornou R$ 10,00.

Portanto, a cobertura é importante para avaliar o quanto do código foi testado, mas também é necessário verificar se os resultados estão corretos.

### Considerações finais

A atividade permitiu praticar a criação de testes automatizados com JUnit 5, a utilização do padrão AAA, a análise de valores-limite, o particionamento em classes de equivalência e a construção de tabelas de decisão.

Também foi possível utilizar o JaCoCo para analisar a cobertura do código e identificar divergências entre as regras esperadas e o comportamento da implementação.

Os testes demonstraram que uma boa cobertura não significa necessariamente que o sistema esteja livre de defeitos.

O código de produção foi preservado durante toda a investigação, mantendo registradas as quatro falhas identificadas.

---

## 12. Como executar o projeto

É necessário ter Java e Maven instalados.

### Executar os testes

Na pasta principal do projeto, execute:

```bash
mvn test
```

### Gerar o relatório de cobertura

Para gerar o relatório mesmo com falhas nos testes, execute:

```bash
mvn clean verify "-Dmaven.test.failure.ignore=true"
```

Depois, abra o arquivo:

```text
target/site/jacoco/index.html
```

Esse arquivo apresenta os resultados da cobertura de instruções e ramos.

---

## 13. Repositório GitHub

O código-fonte e os testes automatizados estão disponíveis no seguinte repositório:

**GitHub:**  
https://github.com/DanielCrisostomo-20/projeto-loja

---

**Instituto Federal do Piauí – IFPI**  
**Engenharia de Software III – Testes de Software**  
**Atividade prática: Testes de unidade e cobertura de código**

