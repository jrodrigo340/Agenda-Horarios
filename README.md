# 📅 Agenda Horários - API CRUD com Spring Boot

API REST desenvolvida com **Spring Boot** para gerenciamento de agendamentos.  
O sistema permite criar, buscar, atualizar e deletar horários de atendimento.

Projeto desenvolvido com foco em prática de arquitetura em camadas e uso do Spring Data JPA.

---

## 🚀 Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database (em memória)
- Lombok
- Maven

---

## 🏗️ Arquitetura do Projeto

O projeto segue arquitetura em camadas:

controller → service → repository → entity

### 📂 Estrutura
digo_agenda_horarios

├── controller

├── services

├── infrastructure

│ ├── entity

│ └── repository

└── resources

---

## ⚙️ Configuração do Banco

O projeto utiliza **H2 Database em memória**.

### 🔎 Console do H2

Após iniciar a aplicação:

http://localhost:8080/agendamentos

Configuração:

JDBC URL: 
jdbc:h2:mem:agendamentos-db

User: 
sa

Password: (vazio)

---

## 📌 Endpoints da API

Base URL: http://localhost:8080/agendamentos

---

### ✅ Criar Agendamento

**POST** `/agendamentos`

```json
{
  "service": "Corte de Cabelo",
  "client": "João",
  "professional": "Carlos",
  "phoneClient": "11999999999",
  "dateTimeScheduling": "2026-02-15T14:00:00"
}
```
---

🔍 Buscar Agendamentos por Dia

GET /agendamentos?date=2026-02-15

---

❌ Deletar Agendamento

DELETE /agendamentos?client=João&dateTimeScheduling=2026-02-15T14:00:00

---

🧠 Regras de Negócio

Não permite dois agendamentos para o mesmo serviço no mesmo intervalo de 1 hora.

Atualização mantém o ID original.

Busca retorna todos os agendamentos dentro do intervalo do dia.

---

▶️ Como Rodar o Projeto

1️⃣ Clonar o repositório
git clone https://github.com/seu-usuario/agenda-horarios.git

2️⃣ Entrar na pasta
cd agenda-horarios

3️⃣ Rodar a aplicação
./mvnw spring-boot:run

---

📬 Testes

Você pode testar usando:

Postman

Insomnia

Thunder Client (VS Code)
