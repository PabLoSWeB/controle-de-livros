# 📚 Controle de Livros — API REST

API REST desenvolvida em Java com Spring Boot para gerenciamento de acervo de livros, incluindo controle de empréstimo e devolução.

## 🎯 Sobre o projeto

Este projeto simula o backend de um sistema de biblioteca, permitindo cadastrar, consultar, atualizar e remover livros, além de controlar o status de empréstimo de cada exemplar. Foi desenvolvido com foco em boas práticas de arquitetura REST, separação de responsabilidades e tratamento consistente de erros.

## 🚀 Tecnologias utilizadas

- **Java 17+**
- **Spring Boot**
- **Spring Data JPA**
- **PostgreSQL**
- **Bean Validation** (validação de dados de entrada)
- **Lombok**
- **Maven**

## 🏗️ Arquitetura

O projeto segue uma arquitetura em camadas, com separação clara de responsabilidades:

```
Controller → Service → Repository → Entity
                ↕
              DTOs (Request / Response)
```

- **Controller**: expõe os endpoints REST e lida com requisições/respostas HTTP
- **Service**: concentra as regras de negócio (ex: não permitir emprestar um livro já emprestado)
- **Repository**: interface com o banco de dados via Spring Data JPA
- **DTOs**: separam o que a API recebe (`Request`) do que ela expõe (`Response`), evitando vazar a estrutura interna da entidade
- **Exceptions customizadas + GlobalExceptionHandler**: tratamento centralizado de erros, retornando respostas HTTP consistentes (404, 409, etc.)

## 📋 Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| `POST` | `/livro/salvar` | Cadastra um novo livro |
| `GET` | `/livro/listar` | Lista todos os livros |
| `GET` | `/livro/id/{id}` | Busca um livro por ID |
| `GET` | `/livro/titulo?titulo=...` | Busca livros por título (contém, ignore case) |
| `GET` | `/livro/emprestados` | Lista livros atualmente emprestados |
| `GET` | `/livro/disponiveis` | Lista livros disponíveis para empréstimo |
| `PATCH` | `/livro/emprestado/{id}` | Marca um livro como emprestado |
| `PATCH` | `/livro/devolver/{id}` | Marca um livro como devolvido |
| `DELETE` | `/livro/deletar/{id}` | Remove um livro do acervo |

### Por que PATCH e não PUT?

Os endpoints de empréstimo/devolução usam `PATCH` propositalmente: eles alteram **apenas o status** (`emprestado`) do recurso, sem exigir o reenvio do objeto completo — diferente de um `PUT`, que substituiria o recurso inteiro. Essa escolha reflete corretamente a semântica HTTP para atualizações parciais de estado.

## ⚠️ Tratamento de erros

A API utiliza exceptions customizadas para os principais cenários de erro:

- `LivroNaoEncontradoException` → HTTP 404
- `LivroEmprestadoException` → HTTP 409 (tentativa de emprestar um livro já emprestado)
- `LivroNaoEmprestadoException` → HTTP 409 (tentativa de devolver um livro que não está emprestado)

Todos os erros são capturados por um `GlobalExceptionHandler`, retornando um corpo de resposta padronizado com timestamp, status, tipo de erro e mensagem.

## ▶️ Como rodar o projeto

### Pré-requisitos
- Java 17+
- Maven
- PostgreSQL rodando localmente (ou ajustar as configurações de conexão)

### Passos

```bash
# Clone o repositório
git clone https://github.com/PabLoSWeB/controle-de-livros.git
cd controle-de-livros

# Configure o banco de dados em src/main/resources/application.properties
# (veja application-example.properties como referência)

# Rode o projeto
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

## 🔭 Próximos passos

- Implementar relacionamento `Autor` ↔ `Livro` (`@OneToMany` / `@ManyToOne`), substituindo o campo de texto livre por uma entidade própria
- Adicionar endpoint de atualização (`PUT`/`PATCH`) para título e autor
- Cobertura de testes automatizados com JUnit e Mockito
- Autenticação com Spring Security (JWT)

## 👤 Autor

**Pablo Ribeiro**
[LinkedIn](https://www.linkedin.com/in/pablo-ribeiro-3794b1379) • [GitHub](https://github.com/PabLoSWeB)
