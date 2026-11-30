# Baozi Store API

API REST para cadastro e consulta de clientes, produtos e pedidos de uma loja
fictícia de baozi. O projeto foi desenvolvido como atividade prática de
Desenvolvimento Web Back-End.

## Tecnologias

- Java 25
- Spring Boot 4.2.0
- Spring MVC e Spring Data JPA
- MySQL 8
- Maven Wrapper

## Requisitos

- JDK 25 instalado e disponível no `PATH`
- MySQL 8 em execução
- Git, caso o projeto seja clonado do repositório

O Maven Wrapper (`./mvnw`) está incluído, portanto não é necessário instalar
Maven separadamente.

## Configuração do banco de dados

No MySQL, crie o banco e um usuário local para a aplicação. Substitua o valor
de exemplo por uma senha definida na sua máquina:

```sql
CREATE DATABASE baozi_store CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
CREATE USER 'baozi_app'@'localhost' IDENTIFIED BY 'defina-uma-senha-local';
GRANT ALL PRIVILEGES ON baozi_store.* TO 'baozi_app'@'localhost';
```

Na raiz do projeto, crie o arquivo local `.env` a partir do exemplo:

```bash
cp .env.example .env
```

Edite `.env` e informe os dados de conexão do seu MySQL. A aplicação carrega
essas variáveis ao iniciar. **Não publique o `.env` nem coloque credenciais no
código**; o `.gitignore` já exclui esse arquivo. O `.env.example` contém apenas
valores de exemplo e pode ser compartilhado.

## Executar a aplicação

Na raiz do projeto, execute:

```bash
./mvnw spring-boot:run
```

Quando a inicialização terminar, a API estará disponível em
`http://localhost:8080`.

## Endpoints

Todas as rotas recebem e retornam JSON. Para pedidos, envie os IDs de um
cliente e de um produto que já existam.

| Método | Rota | Ação |
|---|---|---|
| `POST` | `/api/clientes` | Criar cliente |
| `GET` | `/api/clientes` | Listar clientes |
| `GET` | `/api/clientes/{id}` | Consultar cliente |
| `PUT` | `/api/clientes/{id}` | Atualizar cliente |
| `DELETE` | `/api/clientes/{id}` | Excluir cliente |
| `POST` | `/api/produtos` | Criar produto |
| `GET` | `/api/produtos` | Listar produtos |
| `GET` | `/api/produtos/{id}` | Consultar produto |
| `PUT` | `/api/produtos/{id}` | Atualizar produto |
| `DELETE` | `/api/produtos/{id}` | Excluir produto |
| `POST` | `/api/pedidos` | Criar pedido |
| `GET` | `/api/pedidos` | Listar pedidos |
| `GET` | `/api/pedidos/{id}` | Consultar pedido |
| `PUT` | `/api/pedidos/{id}` | Atualizar pedido |
| `DELETE` | `/api/pedidos/{id}` | Excluir pedido |

As operações de criação retornam `201 Created`; consultas e atualizações
bem-sucedidas retornam `200 OK`; exclusões bem-sucedidas retornam
`204 No Content`. IDs não encontrados retornam `404 Not Found`. Não é possível
excluir um cliente ou produto que ainda esteja associado a um pedido.

## Testes no Postman

1. Inicie a aplicação localmente.
2. Importe `postman/BaoziStore.postman_collection.json` no Postman.
3. Selecione o **Desktop Agent** para que o Postman Web consiga acessar
   `localhost`.
4. Execute a coleção na ordem apresentada. Ela cria as entidades, executa as
   consultas, testa as atualizações e exclui os registros no final.

## Documentação da atividade

- [`docs/entrega.md`](docs/entrega.md): conteúdo organizado no formato da
  atividade; revise a formatação antes de exportar o PDF final.
- [`docs/diagrama-caso-de-uso.puml`](docs/diagrama-caso-de-uso.puml): fonte do
  diagrama de caso de uso.
- [`docs/diagrama-caso-de-uso.png`](docs/diagrama-caso-de-uso.png): imagem
  renderizada do diagrama.
- `docs/postman-evidence/`: capturas das requisições e do resultado do Runner.
