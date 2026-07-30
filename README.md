# 🏥 Sistema de Agendamento para Clínica

Projeto desenvolvido com **Spring Boot** como estudo de desenvolvimento backend utilizando arquitetura em camadas, JPA/Hibernate e banco de dados relacional.

## 📖 Sobre o projeto

O sistema permite gerenciar o funcionamento de uma clínica médica, realizando o cadastro de usuários, pacientes, médicos, especialidades e consultas.

---

## 🚀 Tecnologias

* Java 21
* Spring Boot
* Spring Data JPA
* Hibernate
* Maven
* MySQL
* Lombok

---

## 📂 Estrutura do projeto

```
src
 ├── controller
 ├── service
 ├── repository
 ├── model
 ├── enums
 └── resources
```

O projeto segue a arquitetura em camadas:

* **Controller** → recebe as requisições HTTP.
* **Service** → implementa as regras de negócio.
* **Repository** → acesso ao banco de dados.
* **Model** → entidades do sistema.

---

## 📌 Funcionalidades

### Usuário

* Cadastro
* Atualização
* Exclusão
* Consulta

### Paciente

* Cadastro
* Atualização
* Exclusão
* Consulta

### Médico

* Cadastro
* Atualização
* Exclusão
* Consulta

### Especialidade

* Cadastro
* Atualização
* Exclusão
* Consulta

### Consulta

* Agendamento de consultas
* Remarcação
* Cancelamento
* Consulta por ID
* Listagem

---

## ✔ Regras de negócio implementadas

* O médico deve existir para receber um agendamento.
* O paciente deve existir para receber um agendamento.
* Não é permitido agendar consultas em datas passadas.
* Não é permitido agendar duas consultas para o mesmo médico no mesmo horário.
* Apenas consultas com status **AGENDADA** podem ser remarcadas.
* Apenas consultas com status **AGENDADA** podem ser canceladas.

---

## 🗂 Modelagem

Este repositório contém:

## Diagrama de Classes
![Diagrama de Classes](Diagramas/diagrama-de-classes.png)

## Modelo Entidade-Relacionamento (DER)
![Diagrama de Entidade-Relacionamento](Diagramas/diagrama-E-R.jpg)

## Diagrama de Casos de Uso
![Diagrama de Casos de Uso](Diagramas/diagrama-de-casos-de-uso.png)

---

## 🔧 Próximas etapas

* Implementação dos Controllers
* Criação dos DTOs
* Validação dos dados de entrada
* Tratamento global de exceções
* Testes utilizando Postman
* Documentação da API

---

## 🎯 Objetivo

Este projeto foi desenvolvido com fins de estudo para aprofundar conhecimentos em Java, Spring Boot, arquitetura em camadas, JPA/Hibernate e construção de APIs REST.
