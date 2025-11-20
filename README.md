# 📚 Sistema Academico - API RESTful de Gerenciamento Acadêmico

Este projeto implementa uma **API RESTful** para o gerenciamento de um Sistema Acadêmico, permitindo operações CRUD (Create, Read, Update, Delete) nas principais entidades de um ambiente educacional.

A URL base para os endpoints é:

```

[http://localhost:8080/api/v1](http://localhost:8080/api/v1)

````

---

## ✨ Funcionalidades Principais

O sistema gerencia dados centrais da instituição, com as seguintes capacidades:

- **Gerenciamento de Alunos:** Cadastro, consulta, atualização e exclusão de estudantes.  
- **Gerenciamento de Cursos:** Definição e manutenção da grade de cursos.  
- **Gerenciamento de Matrículas:** Associação de alunos a cursos e controle de status.  
- **Gerenciamento de Professores:** Controle de informações dos docentes.

---

## 🚀 Rotas da API (Endpoints) e Estrutura JSON

### 1. 🎓 Alunos (/alunos)

| Método | Rota          | Descrição                       | Status Sucesso |
|--------|---------------|---------------------------------|----------------|
| POST   | /alunos       | Cadastra um novo aluno           | 200 OK         |
| GET    | /alunos       | Lista todos os alunos            | 200 OK         |
| GET    | /alunos/{id}  | Busca um aluno pelo ID           | 200 OK         |
| DELETE | /alunos/{id}  | Remove um aluno pelo ID          | 200 OK         |

**Exemplo de Requisição (POST /alunos):**
```json
{
  "nome": "Aluno Teste",
  "email": "aluno.teste@email.com",
  "matricula": "20251120"
}
````

---

### 2. 📘 Cursos (/cursos)

| Método | Rota         | Descrição                      | Status Sucesso |
| ------ | ------------ | ------------------------------ | -------------- |
| POST   | /cursos      | Cria um novo curso             | 200 OK         |
| GET    | /cursos      | Lista todos os cursos          | 200 OK         |
| GET    | /cursos/{id} | Busca um curso pelo ID         | 200 OK         |
| PUT    | /cursos/{id} | Atualiza completamente o curso | 200 OK         |
| DELETE | /cursos/{id} | Deleta um curso pelo ID        | 200 OK         |

**Exemplo de Requisição (POST /cursos):**

```json
{
  "nome": "Curso Teste",
  "cargaHoraria": 120
}
```

---

### 3. 📖 Disciplinas (/disciplinas)

| Método | Rota              | Descrição                    | Status Sucesso | Observações            |
| ------ | ----------------- | ---------------------------- | -------------- | ---------------------- |
| POST   | /disciplinas      | Cadastra uma nova disciplina | 201 Created    | Retorna ResponseEntity |
| GET    | /disciplinas      | Lista todas as disciplinas   | 200 OK         |                        |
| GET    | /disciplinas/{id} | Busca uma disciplina por ID  | 200 OK / 404   |                        |
| PUT    | /disciplinas/{id} | Atualiza completamente       | 200 OK / 404   |                        |
| DELETE | /disciplinas/{id} | Deleta a disciplina          | 204 No Content | 404 se não encontrado  |

**Exemplo de Requisição (POST /disciplinas):**

```json
{
  "nome": "Disciplina Teste",
  "creditos": 4,
  "cursoId": 1,
  "professorId": 1
}
```

---

### 4. 📝 Matrículas (/matriculas)

| Método | Rota             | Descrição                   | Status Sucesso | Observações        |
| ------ | ---------------- | --------------------------- | -------------- | ------------------ |
| POST   | /matriculas      | Realiza uma nova matrícula  | 201 Created    | Espera DTO com IDs |
| GET    | /matriculas      | Lista todas as matrículas   | 200 OK         |                    |
| GET    | /matriculas/{id} | Busca matrícula por ID      | 200 OK         |                    |
| PUT    | /matriculas/{id} | Atualiza matrícula (status) | 200 OK         |                    |
| DELETE | /matriculas/{id} | Deleta uma matrícula        | 200 OK         |                    |

**Exemplo de Requisição (POST /matriculas):**

```json
{
  "alunoId": 1,
  "disciplinaId": 1
}
```

---

### 5. 👨‍🏫 Professores (/professores)

| Método | Rota              | Descrição                  | Status Sucesso |
| ------ | ----------------- | -------------------------- | -------------- |
| POST   | /professores      | Cria um novo professor     | 200 OK         |
| GET    | /professores      | Lista todos os professores | 200 OK         |
| GET    | /professores/{id} | Busca professor por ID     | 200 OK         |
| PUT    | /professores/{id} | Atualiza completamente     | 200 OK         |
| DELETE | /professores/{id} | Deleta professor pelo ID   | 200 OK         |

**Exemplo de Requisição (POST /professores):**

```json
{
  "nome": "Professor Teste",
  "email": "professor.teste@email.com"
}
```

---

## 📄 Acesso à Documentação (Swagger UI)

A interface interativa do Swagger UI permite visualizar todos os modelos, endpoints e realizar testes na API.

**Como Acessar:**

1. Garanta que a aplicação esteja em execução.
2. Abra o navegador em:

```
http://localhost:8080/swagger-ui.html
```

---

## 📈 Testes de Performance com JMeter

Para testes de carga e desempenho, configure o Apache JMeter seguindo os endpoints acima.

**Exemplo POST /alunos no JMeter:**

* HTTP Request Sampler:

  * Method: POST
  * Path: /alunos
  * HTTP Header Manager: `Content-Type: application/json`

**Body Data:**

```json
{
  "nome": "Aluno Teste ${__threadNum}",
  "email": "teste-${__threadNum}@jmeter.com",
  "matricula": "${__threadNum}"
}
