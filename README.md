📚 Controle de Livros — API REST

API REST desenvolvida em Java com Spring Boot para gerenciamento de acervo de livros, incluindo controle de empréstimo, devolução e gestão de autores.

🎯 Sobre o projeto

Este projeto simula o backend de um sistema de biblioteca, permitindo cadastrar, consultar, atualizar e remover livros e autores, além de controlar o status de empréstimo de cada exemplar. Foi desenvolvido com foco em boas práticas de arquitetura REST, separação de responsabilidades, relacionamento entre entidades, paginação e tratamento consistente de erros.

🚀 Tecnologias utilizadas
Java 17+
Spring Boot
Spring Data JPA
PostgreSQL
Bean Validation (validação de dados de entrada)
springdoc-openapi (documentação Swagger/OpenAPI)
Lombok
Maven
🏗️ Arquitetura

O projeto segue uma arquitetura em camadas, com separação clara de responsabilidades:

Controller → Service → Repository → Entity
                ↕
              DTOs (Request / Response)
Controller: expõe os endpoints REST e lida com requisições/respostas HTTP
Service: concentra as regras de negócio (ex: não permitir emprestar um livro já emprestado)
Repository: interface com o banco de dados via Spring Data JPA
DTOs: separam o que a API recebe (Request) do que ela expõe (Response), evitando vazar a estrutura interna da entidade
Exceptions customizadas + GlobalExceptionHandler: tratamento centralizado de erros, retornando respostas HTTP consistentes (404, 409, etc.)
Modelo de dados

Livro possui um relacionamento @ManyToOne com Autor (um autor pode ter vários livros, @OneToMany do lado de Autor).

📋 Endpoints
Livro
Método	Rota	Descrição
POST	/livro/salvar	Cadastra um novo livro
GET	/livro/listar	Lista todos os livros
GET	/livro/id/{id}	Busca um livro por ID
GET	/livro/titulo?titulo=...	Busca livros por título (contém, ignore case)
GET	/livro/emprestados	Lista livros atualmente emprestados
GET	/livro/disponiveis	Lista livros disponíveis para empréstimo
GET	/livro/page?page=0&size=10	Lista livros de forma paginada
PUT	/livro/atualizar/{id}	Atualiza todos os dados de um livro (título, autor, status)
PATCH	/livro/emprestado/{id}	Marca um livro como emprestado
PATCH	/livro/devolver/{id}	Marca um livro como devolvido
DELETE	/livro/deletar/{id}	Remove um livro do acervo
Autor
Método	Rota	Descrição
POST	/autor/salvo	Cadastra um novo autor
GET	/autor/listar	Lista todos os autores
GET	/autor/buscar/{id}	Busca um autor por ID
GET	/autor/nome?nome=...	Busca autores por nome (contém, ignore case)
PUT	/autor/trocar/{id}	Atualiza os dados de um autor
DELETE	/autor/deletar/{id}	Remove um autor

Total: 17 endpoints entre os dois recursos.

Por que PATCH e não PUT (nos endpoints de empréstimo)?

Os endpoints de empréstimo/devolução usam PATCH propositalmente: eles alteram apenas o status (emprestado) do recurso, sem exigir o reenvio do objeto completo — diferente de um PUT, que substitui o recurso inteiro. Essa escolha reflete corretamente a semântica HTTP para atualizações parciais de estado.

📖 Documentação da API (Swagger)

Todos os endpoints estão documentados via Swagger/OpenAPI, incluindo exemplos de requisição e descrição dos códigos de resposta HTTP.

Com o projeto rodando, acesse:

http://localhost:8080/swagger-ui.html
⚠️ Tratamento de erros

A API utiliza exceptions customizadas para os principais cenários de erro:

LivroNaoEncontradoException → HTTP 404
LivroEmprestadoException → HTTP 409 (tentativa de emprestar um livro já emprestado)
LivroNaoEmprestadoException → HTTP 409 (tentativa de devolver um livro que não está emprestado)
AutorNaoEncontrado → HTTP 404 (autor referenciado não existe)

Todos os erros são capturados por um GlobalExceptionHandler, retornando um corpo de resposta padronizado com timestamp, status, tipo de erro e mensagem.

▶️ Como rodar o projeto
Pré-requisitos
Java 17+
Maven
PostgreSQL rodando localmente (ou ajustar as configurações de conexão)
Passos
bash
# Clone o repositório
git clone https://github.com/PabLoSWeB/controle-de-livros.git
cd controle-de-livros

# Configure o banco de dados em src/main/resources/application.properties
# (veja application-example.properties como referência)

# Rode o projeto
./mvnw spring-boot:run

A API estará disponível em http://localhost:8080.

🔭 Próximos passos
Cobertura de testes automatizados com JUnit e Mockito
Autenticação com Spring Security (JWT)
👤 Autor

Pablo Ribeiro LinkedIn • GitHub