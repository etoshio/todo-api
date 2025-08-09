
# 📝 To-Do List API

API RESTful para gerenciamento de tarefas (To-Do List) com autenticação JWT.

## ✅ Funcionalidades

- Registro e login de usuários
- Criação, listagem, atualização e exclusão de tarefas
- Marcação de status: PENDENTE, EM ANDAMENTO, CONCLUÍDA
- Proteção de rotas com JWT
- Documentação com Swagger/OpenAPI
- Testes com JUnit + Mockito

## 🚀 Tecnologias

- Java 17
- Spring Boot
- Spring Security + JWT
- PostgreSQL
- Spring Data JPA
- Swagger/OpenAPI
- JUnit + Mockito

## 🛠️ Configuração

### 1. Clone o projeto

```bash
git clone https://github.com/seuusuario/todo-api.git
cd todo-api
```

### 2. Configure o banco de dados PostgreSQL

```sql
CREATE DATABASE todo_db;
CREATE USER postgres WITH PASSWORD 'postgres';
GRANT ALL PRIVILEGES ON DATABASE todo_db TO postgres;
```

> As configurações estão em `src/main/resources/application.properties`

### 3. Execute o projeto

```bash
./mvnw spring-boot:run
# ou
mvn spring-boot:run
```

### 4. Acesse o Swagger

```
http://localhost:8080/swagger-ui/index.html
```

### 5. Teste os endpoints

1. Registre um usuário: `POST /auth/register`
2. Faça login: `POST /auth/login`
3. Copie o token JWT retornado
4. Use o token nos endpoints `/tasks` com header:
```
Authorization: Bearer SEU_TOKEN
```

### 6. Executar testes

```bash
mvn test
```

---

## 📦 Endpoints principais

| Método | Rota                  | Descrição                |
|--------|-----------------------|--------------------------|
| POST   | /auth/register        | Criar conta              |
| POST   | /auth/login           | Login com JWT            |
| GET    | /tasks                | Listar tarefas do usuário|
| POST   | /tasks                | Criar nova tarefa        |
| PUT    | /tasks/{id}           | Atualizar tarefa         |
| DELETE | /tasks/{id}           | Excluir tarefa           |
| PATCH  | /tasks/{id}/status    | Atualizar status da tarefa |



