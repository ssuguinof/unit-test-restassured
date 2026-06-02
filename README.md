# Projeto modelo de testes de API com Rest Assured

Projeto Maven com exemplos de testes automatizados para a API publica
[JSONPlaceholder](https://jsonplaceholder.typicode.com/).

## Tecnologias

- Java 8 ou superior
- Maven
- Rest Assured
- JUnit 5
- Allure Report

## Executar os testes

```bash
mvn test
```

Executar somente os testes de leitura:

```bash
mvn -Dgroups=read test
```

Executar somente os testes de escrita simulada:

```bash
mvn -Dgroups=write test
```

Executar somente os testes de contrato:

```bash
mvn -Dgroups=contract test
```

## Relatorio navegavel

Ao executar os testes, o Allure salva os resultados em `target/allure-results`.
Para gerar o relatorio HTML:

```bash
mvn allure:report
```

Abra o arquivo:

```text
target/site/allure-maven-plugin/index.html
```

Para gerar o relatorio e iniciar um servidor local:

```bash
mvn allure:serve
```

## GitHub Actions

O workflow `.github/workflows/api-tests.yml` executa a suite completa em:

- push para a branch `main`;
- pull request direcionado para `main`;
- execucao manual pela aba **Actions** do GitHub.

Ao final da pipeline, acesse a execucao na aba **Actions** e baixe o artefato
`allure-html-report`. Extraia o arquivo e abra `index.html` para navegar pelo
relatorio. A pipeline tambem publica os artefatos `surefire-reports` e
`allure-results`.

Por padrao, os testes usam `https://jsonplaceholder.typicode.com`. Para apontar
para outro ambiente, defina a variavel `API_BASE_URI` ou a propriedade Maven:

```bash
mvn -Dapi.baseUri=https://example.com test
```

## Estrutura

```text
src/test/java/br/com/automacaoapi
|-- config
|   |-- ApiConfig.java
|   `-- BaseApiTest.java
`-- tests
    |-- contract
    |   `-- ApiContractTest.java
    |-- comments
    |   `-- CommentsReadTest.java
    `-- posts
        |-- PostsReadTest.java
        `-- PostsWriteTest.java
```

- `config`: configuracao compartilhada do Rest Assured e dos ambientes.
- `tests`: cenarios organizados por recurso da API.
- `src/test/resources/schemas`: contratos JSON Schema das respostas.

O JSONPlaceholder simula operacoes de escrita. Requisicoes `POST`, `PUT` e
`DELETE` retornam respostas validas, mas nao persistem alteracoes.
