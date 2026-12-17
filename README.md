# Java JDBC + H2 | Testes de Integração

Projeto de estudo desenvolvido para praticar **testes de integração em aplicações Java utilizando JDBC e banco de dados H2 em memória**, sem a necessidade de modificar ou utilizar o banco de dados MySQL original.

O objetivo é validar métodos de consulta SQL utilizando dados controlados, garantindo que as regras de negócio sejam respeitadas.

## 🎯 Objetivo do projeto

Simular um cenário real de uma aplicação Java que realiza consultas em um banco de dados MySQL.

O cenário utilizado consiste em um método responsável por consultar a tabela `pessoa` e retornar somente pessoas maiores de 18 anos.

Para testar essa funcionalidade, foi utilizado o banco H2 em memória, permitindo:

- Criar uma estrutura de banco de dados independente.
- Inserir registros fictícios para os testes.
- Executar consultas SQL utilizando JDBC.
- Validar os resultados retornados pelo DAO.
- Depurar a execução dos métodos pelo IntelliJ IDEA.
- Garantir que os testes não interfiram no banco de dados original.

## 🛠️ Tecnologias utilizadas

| Tecnologia | Utilização |
|---|---|
| Java 8 | Linguagem de programação |
| JDBC | Acesso e manipulação de dados |
| H2 Database | Banco de dados em memória |
| JUnit 4 | Framework de testes |
| Maven | Gerenciamento de dependências |
| IntelliJ IDEA | IDE de desenvolvimento |

## 📂 Estrutura do projeto

```text
TesteIntegracaoH2/
│
├── pom.xml
│
└── src/
    ├── main/
    │   └── java/
    │       └── org/example/
    │           ├── dao/
    │           │   └── PessoaDao.java
    │           │
    │           └── model/
    │               └── Pessoa.java
    │
    └── test/
        └── java/
            └── com/test/dao/
                └── PessoaDAOTest.java
```

## 🧪 Cenário de teste

Foi criada uma tabela `pessoa` no banco H2 com os seguintes campos:

| Campo | Tipo |
|---|---|
| cpf | VARCHAR(11) |
| nome | VARCHAR(100) |
| idade | INT |

Durante a preparação do teste, são inseridos três registros fictícios:

| Nome | Idade | Resultado esperado |
|---|---:|---|
| João | 27 | Retornado |
| Maria | 16 | Não retornado |
| Pedro | 18 | Não retornado |

A regra de negócio estabelece que somente pessoas com idade superior a 18 anos devem aparecer no resultado.

## 🔎 Consulta SQL utilizada

```sql
SELECT cpf, nome, idade
FROM pessoa
WHERE idade > 18;
```

A consulta utiliza o operador `>` para garantir que pessoas com exatamente 18 anos não sejam incluídas.

## ⚙️ Funcionamento dos testes

O teste de integração foi desenvolvido utilizando JUnit 4 e segue três etapas:

### 1. Preparação — @Before

Responsável por preparar o ambiente de testes:

- Estabelecer conexão com o banco H2.
- Criar a tabela `pessoa`.
- Inserir os registros fictícios.
- Instanciar o DAO.

### 2. Execução — @Test

Executa o método `listarMaioresDe18()` da classe `PessoaDao`.

O método recebe uma conexão JDBC e executa a consulta SQL no banco H2.

São realizadas as seguintes validações:

```java
assertEquals(1, resultado.size());

assertEquals("João", resultado.get(0).getNome());

assertEquals(27, resultado.get(0).getIdade());

assertTrue(resultado.get(0).getIdade() > 18);
```

### 3. Finalização — @After

Responsável por fechar a conexão JDBC após a execução do teste.

## ▶️ Como executar o projeto

### Pré-requisitos

- JDK compatível com Java 8.
- IntelliJ IDEA.
- Maven.

### Executando pelo IntelliJ IDEA

1. Clone o repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Aguarde o Maven baixar as dependências.
4. Localize `PessoaDAOTest.java`.
5. Clique com o botão direito na classe.
6. Selecione `Run 'PessoaDAOTest'`.

### Executando pelo Maven

No terminal, dentro da pasta do projeto, execute
