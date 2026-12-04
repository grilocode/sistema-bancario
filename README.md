# Sistema Bancário (JDBC)

Sistema bancário desenvolvido em Java puro para gerenciamento de contas e operações financeiras, com persistência manual de dados utilizando JDBC e PostgreSQL.

> **Evolução do Projeto:** Este repositório representa a primeira versão do sistema, focada nos fundamentos de Orientação a Objetos, padrão Repository, SQL puro e gerenciamento manual de conexões. Confira a versão evoluída para arquitetura REST com Spring Boot e JPA no repositório [core-banking-api](https://github.com).

## Funcionalidades

- Cadastro de clientes e abertura de contas (Corrente e Poupança).
- Controle de status de contas e transações.
- Consulta e listagem de contas cadastradas.
- Realização de depósitos e saques com regras específicas por tipo de conta.
- Transferência de valores entre contas com controle transacional.
- Consulta de saldo atualizado e histórico de transações.
- Validação de regras de negócio e tratamento de exceções personalizadas.

## Tecnologias utilizadas

| Tecnologia | Descrição |
|---|---|
| Java | Linguagem de desenvolvimento e Orientação a Objetos |
| JDBC | Conectividade e execução de queries SQL manuais |
| PostgreSQL | Sistema gerenciador de banco de dados relacional |
| Maven | Gerenciamento de dependências e build |

## Arquitetura do projeto

```text
src/main/
├── java/
│   ├── app/
│   │   └── Main.java
│   ├── enums/
│   │   ├── StatusConta.java
│   │   ├── StatusTransacao.java
│   │   ├── TipoConta.java
│   │   └── TipoTransacao.java
│   ├── exceptions/
│   ├── model/
│   │   ├── Cliente.java
│   │   ├── ContaBancaria.java
│   │   ├── ContaCorrente.java
│   │   ├── ContaPoupanca.java
│   │   └── Transacao.java
│   ├── repository/
│   │   ├── impl/
│   │   │   ├── ClienteRepositoryImpl.java
│   │   │   ├── ContaRepositoryImpl.java
│   │   │   └── TransacaoRepositoryImpl.java
│   │   ├── infrastructure/
│   │   │   ├── ConnectionFactory.java
│   │   │   └── DaoFactory.java
│   │   ├── ClienteRepository.java
│   │   ├── ContaRepository.java
│   │   └── TransacaoRepository.java
│   └── service/
│       └── ServicoBancario.java
└── resources/
    └── db.properties
```

## Execução

**Pré-requisitos:**
- Java JDK instalado.
- PostgreSQL instalado e configurado.
- IDE ou ambiente de desenvolvimento compatível com Java.

**Passos:**

1. Clone o repositório:

```bash
git clone https://github.com/grilocode/sistema-bancario-jdbc
```

2. Abra o projeto na sua IDE e aguarde o carregamento do Maven.
3. Configure as credenciais de acesso ao PostgreSQL no arquivo `src/main/resources/db.properties`.
4. Localize a classe `Main.java`, no pacote `app`.
5. Execute o método `main()`.

A aplicação será executada no console, processando as operações financeiras e exibindo os resultados no terminal.
