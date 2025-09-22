# Sistema Bancário — Cliente (API REST)

Este repositório implementa uma API REST para **gerenciar clientes** de um sistema bancário, seguindo arquitetura em camadas (**Entity, Repository, Service, Controller e DTO**).  
As respostas da API retornam **ClienteDTO**; as requisições de criação/atualização recebem o **Cliente** completo.

---

## 🚀 Tecnologias

- Java 17+
- Spring Boot (Web, Validation, Data JPA)
- JPA/Hibernate
- Banco H2 (dev) ou PostgreSQL (prod)
- Maven

---

## 📂 Estrutura do Projeto

src/main/java/.../banco
├── controller
│ └── ClienteController.java
├── dto
│ └── ClienteDTO.java
├── entity
│ └── Cliente.java
├── repository
│ └── ClienteRepository.java
├── service
│ └── ClienteService.java
└── BancoApplication.java


---

## ▶️ Como Executar

```bash
# Build do projeto
mvn clean package

# Executar aplicação
mvn spring-boot:run
# ou
java -jar target/*.jar

A API ficará disponível em: http://localhost:8080
