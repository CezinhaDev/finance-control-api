# 📊 Finance Control API

API REST desenvolvida com **Java e Spring Boot** para controle de gastos pessoais, permitindo o gerenciamento de categorias e despesas de forma simples e organizada.

Este projeto foi desenvolvido com foco em boas práticas, arquitetura em camadas e padrões amplamente utilizados no mercado.

---

## 🚀 Tecnologias Utilizadas

- Java 21  
- Spring Boot 3  
- Spring Web  
- Spring Data JPA  
- Bean Validation  
- PostgreSQL  
- Lombok  
- Swagger / OpenAPI (Springdoc)  

---

## 📌 Funcionalidades

### 🔹 Categorias

- Criar categoria  
- Listar todas as categorias  
- Buscar categoria por ID  
- Atualizar categoria  
- Deletar categoria  

### 🔹 Despesas

- Criar despesas  
- Listar todas as despesas  
- Buscar despesas por ID  
- Atualizar despesas  
- Deletar despesas  

---

## 🧱 Arquitetura do Projeto

O projeto segue a arquitetura em camadas:

controllers → Entrada da aplicação (REST)
services → Regras de negócio
repositories → Acesso ao banco
dtos → Transferência de dados
mappers → Conversão entre Entity e DTO
exceptions → Tratamento de erros
config → Configurações gerais

yaml
Copiar código

---

## 🔗 Documentação da API (Swagger)

Após iniciar a aplicação, acesse:

http://localhost:8080/swagger-ui/index.html

yaml
Copiar código

---

## ⚙️ Como Executar o Projeto

### ✅ Pré-requisitos

- Java 21  
- Maven  
- PostgreSQL  

---

### ✅ Configurar o banco

No arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/finance_db
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
✅ Rodar o projeto

mvn spring-boot:run
🧪 Testes
Você pode testar a API com:

Swagger

Postman

Insomnia

Exemplo de JSON para criar categoria
json
Copiar código
{
  "name": "Alimentação"
}
📂 Estrutura de Pastas

src/main/java/com/gastos/simples/finance_control_api
├── controllers
├── dtos
├── entities
├── mappers
├── repositories
├── services
├── exceptions
└── config
🎯 Objetivo do Projeto
Projeto desenvolvido para fins de estudo e portfólio, aplicando conceitos como:

Arquitetura em camadas

DTOs e Mappers

Boas práticas com Spring Boot

Documentação com Swagger

👨‍💻 Autor
César Henrique