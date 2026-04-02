# 📒 API REST - Gerenciamento de Contatos

API REST para gerenciamento de contatos pessoais desenvolvida com Spring Boot e Spring Data JPA.

## 🛠️ Tecnologias
- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database (memória)
- SpringDoc OpenAPI (Swagger)
- Maven

## 📌 Endpoints
| Método | Endpoint                        | Descrição             |
|--------|---------------------------------|-----------------------|
| GET    | /api/contatos                   | Listar todos          |
| GET    | /api/contatos/{id}              | Buscar por ID         |
| GET    | /api/contatos/pesquisa?nome=... | Pesquisar por nome    |
| POST   | /api/contatos                   | Criar contato         |
| PUT    | /api/contatos/{id}              | Atualizar contato     |
| DELETE | /api/contatos/{id}              | Deletar contato       |

## ▶️ Como executar
1. Clone o repositório
2. Abra no IntelliJ IDEA
3. Execute a classe `ContatoApplication`
4. Acesse a documentação: http://localhost:8080/swagger-ui.html

## 🗄️ Console H2
Acesse http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:contatodb`
- Usuário: `sa`
- Senha: *(vazio)*