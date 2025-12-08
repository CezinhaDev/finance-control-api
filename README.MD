📊 Finance Control API

API REST desenvolvida com Java e Spring Boot para controle de gastos pessoais, permitindo o gerenciamento de categorias e despesas de forma simples e organizada.

Este projeto foi desenvolvido com foco em boas práticas, arquitetura em camadas e uso de padrões comuns no mercado.

🚀 Tecnologias Utilizadas

Java 21

Spring Boot 3

Spring Web

Spring Data JPA

Bean Validation

PostgreSQL

Lombok

Swagger / OpenAPI (Springdoc)

📌 Funcionalidades
✅ Categorias

Criar categoria

Listar todas as categorias

Buscar categoria por ID

Atualizar categoria

Deletar categoria

✅ Despesas

Criar despesas

Listar todas as despesas

Buscar despesas por ID

Atualizar despesas

Deletar despesas

🧱 Arquitetura do Projeto

O projeto segue uma arquitetura em camadas:

controllers   → Camada de entrada (REST)
services      → Regras de negócio
repositories  → Acesso ao banco de dados
dtos          → Objetos de transferência de dados
mappers       → Conversão entre Entity e DTO
exceptions    → Tratamento de erros personalizados
config        → Configurações do projeto

🔗 Documentação da API (Swagger)

A API está documentada com Swagger.

Após rodar o projeto, acesse:

http://localhost:8080/swagger-ui/index.html

⚙️ Como Executar o Projeto
Pré-requisitos

Java 21 instalado

Maven instalado

PostgreSQL rodando

Configuração do banco

No arquivo application.properties (ou application.yml):

spring.datasource.url=jdbc:postgresql://localhost:5432/finance_db
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

Subir o projeto
mvn clean
mvn spring-boot:run

🧪 Testar a API

Você pode testar usando:

Swagger

Postman

Insomnia

Exemplo de JSON para criar categoria:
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

📌 Objetivo do Projeto

Este projeto foi desenvolvido com foco em:

Praticar desenvolvimento com Spring Boot

Treinar arquitetura REST

Aplicar DTOs e Mappers

Utilizar boas práticas de código

Criar um projeto para portfólio

👨‍💻 Autor

César Henrique