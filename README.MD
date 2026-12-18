# Finance Control API

API REST desenvolvida com Java e Spring Boot para controle de gastos pessoais, permitindo o gerenciamento de categorias e despesas de forma simples e organizada. Projeto desenvolvido para fins de estudo e portfólio, com foco em boas práticas, arquitetura em camadas e padrões amplamente utilizados no mercado.

## Tecnologias

- Java 21
- Spring Boot 3.2.5 (Spring Web)
- Spring Data JPA / Hibernate
- Bean Validation
- PostgreSQL
- Lombok
- Swagger / OpenAPI (Springdoc)
- Maven (com Maven Wrapper)

## Funcionalidades

### Categorias

- Criar, listar, buscar por ID, atualizar e deletar categorias

### Despesas

- Criar, listar, buscar por ID, atualizar e deletar despesas
- Filtrar despesas por período (data inicial e final)
- Filtrar despesas por faixa de valor (mínimo e máximo)

## Arquitetura

O projeto segue a arquitetura em camadas:

- `controllers` → entrada da aplicação (REST)
- `service` → regras de negócio
- `repository` → acesso ao banco de dados
- `DTO` → transferência de dados
- `mappers` → conversão entre Entity e DTO
- `exceptions` → tratamento de erros
- `Config` → configurações gerais (incluindo o OpenAPI)

## Pré-requisitos

- JDK 21
- PostgreSQL em execução localmente

## Como rodar

1. Clone o repositório:

   ```bash
   git clone https://github.com/CezinhaDev/finance-control-api.git
   cd finance-control-api
   ```

2. Crie o banco de dados no PostgreSQL:

   ```sql
   CREATE DATABASE finance_db;
   ```

3. Configure a conexão em `src/main/resources/application.properties`, usando as suas credenciais locais (não versione senhas reais):

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/finance_db
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha
   spring.jpa.hibernate.ddl-auto=update
   ```

4. Execute a aplicação:

   ```bash
   ./mvnw spring-boot:run
   ```

A API ficará disponível em `http://localhost:8080`.

## Documentação da API (Swagger)

Após iniciar a aplicação, acesse:

```text
http://localhost:8080/swagger-ui/index.html
```

Você também pode testar a API com Postman ou Insomnia.

## Endpoints

### Categorias

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/categories` | Criar categoria |
| `GET` | `/categories` | Listar categorias |
| `GET` | `/categories/{id}` | Buscar categoria por ID |
| `PUT` | `/categories/{id}` | Atualizar categoria |
| `DELETE` | `/categories/{id}` | Deletar categoria |

Exemplo de criação:

```json
{
  "name": "Alimentação",
  "description": "Gastos com alimentação diária"
}
```

### Despesas

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/expenses` | Criar despesa |
| `GET` | `/expenses` | Listar despesas |
| `GET` | `/expenses/{id}` | Buscar despesa por ID |
| `PUT` | `/expenses/{id}` | Atualizar despesa |
| `DELETE` | `/expenses/{id}` | Deletar despesa |
| `GET` | `/expenses/filter/period?start=2024-04-01&end=2024-04-30` | Filtrar despesas por período |
| `GET` | `/expenses/filter/amount?min=10&max=100` | Filtrar despesas por faixa de valor |

Exemplo de criação (a categoria informada em `categoryId` precisa existir):

```json
{
  "description": "Almoço no restaurante",
  "amount": 50.00,
  "date": "2024-04-27",
  "categoryId": 1
}
```

### Verificação

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/test` | Retorna `API is working!` |

## Objetivo do projeto

Aplicar conceitos como arquitetura em camadas, DTOs e Mappers, boas práticas com Spring Boot e documentação com Swagger.

## Autor

César Henrique
