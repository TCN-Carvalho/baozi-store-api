# ATIVIDADE PRÁTICA

**Projeto:** API REST — Baozi Store

**Aluno:** Thiago de Carvalho Nascimento  
**RU:** 5173262  
**Repositório:** [baozi-store-api](https://github.com/TCN-Carvalho/baozi-store-api)

> Rascunho do conteúdo para o PDF final. Revise a formatação antes de exportar.

## 1. Situação fictícia

A Baozi Store é uma pequena loja especializada em pãozinhos chineses. Para
organizar as vendas, a loja utiliza uma API REST que mantém os dados de
clientes, produtos e pedidos.

O cliente **Thiago de Carvalho Nascimento5173262** foi cadastrado no sistema em
`15-11-2026`. A loja oferece o produto **Baozi de carne**, vendido por unidade
ao preço fictício de **R$ 8,50** e disponível em estoque. Em `15-11-2026`, o
cliente realizou um pedido de **2 unidades**. O registro do pedido associa o
cliente ao produto e guarda a quantidade solicitada.

## 2. Diagrama caso de uso

O diagrama UML apresenta o ator **Usuário da API** e os casos de uso de criar,
consultar, atualizar e excluir clientes, produtos e pedidos. O código-fonte
PlantUML está em [`diagrama-caso-de-uso.puml`](diagrama-caso-de-uso.puml).

![Diagrama UML de caso de uso da API REST Baozi Store](diagrama-caso-de-uso.png)

## 3. Especificação da API desenvolvida

### 3.1 Entidades e atributos

| Entidade | Campo | Tipo | Descrição |
|---|---|---|---|
| Cliente | `id` | `Long` | Identificador gerado pelo banco |
| Cliente | `nome` | `String` | Nome do cliente; no cenário contém nome e RU |
| Cliente | `clienteDesde` | `LocalDate` | Data de cadastro, formato ISO `AAAA-MM-DD` |
| Produto | `id` | `Long` | Identificador gerado pelo banco |
| Produto | `nome` | `String` | Nome do produto |
| Produto | `preco` | `BigDecimal` | Preço com duas casas decimais |
| Produto | `estoque` | `Boolean` | Indica se o produto está disponível |
| Pedido | `id` | `Long` | Identificador gerado pelo banco |
| Pedido | `clienteId` | `Long` | ID do cliente associado |
| Pedido | `produtoId` | `Long` | ID do produto associado |
| Pedido | `quantidade` | `Integer` | Quantidade comprada, maior que zero |

No banco, `Pedido` possui chaves estrangeiras para `Cliente` e `Produto`
(`cliente_id` e `produto_id`). A API recebe e retorna os IDs do cliente e do
produto no JSON do pedido.

### 3.2 Endpoints

Base URL local: `http://localhost:8080`

| Método | Endpoint | Descrição | Resposta esperada |
|---|---|---|---|
| `POST` | `/api/clientes` | Cria cliente | `201 Created` |
| `GET` | `/api/clientes` | Lista clientes | `200 OK` |
| `GET` | `/api/clientes/{id}` | Consulta cliente por ID | `200 OK` ou `404 Not Found` |
| `PUT` | `/api/clientes/{id}` | Atualiza cliente | `200 OK` ou `404 Not Found` |
| `DELETE` | `/api/clientes/{id}` | Exclui cliente | `204 No Content` ou `404 Not Found` |
| `POST` | `/api/produtos` | Cria produto | `201 Created` |
| `GET` | `/api/produtos` | Lista produtos | `200 OK` |
| `GET` | `/api/produtos/{id}` | Consulta produto por ID | `200 OK` ou `404 Not Found` |
| `PUT` | `/api/produtos/{id}` | Atualiza produto | `200 OK` ou `404 Not Found` |
| `DELETE` | `/api/produtos/{id}` | Exclui produto | `204 No Content` ou `404 Not Found` |
| `POST` | `/api/pedidos` | Cria pedido | `201 Created` ou `404 Not Found` para referência inválida |
| `GET` | `/api/pedidos` | Lista pedidos | `200 OK` |
| `GET` | `/api/pedidos/{id}` | Consulta pedido por ID | `200 OK` ou `404 Not Found` |
| `PUT` | `/api/pedidos/{id}` | Atualiza pedido | `200 OK` ou `404 Not Found` |
| `DELETE` | `/api/pedidos/{id}` | Exclui pedido | `204 No Content` ou `404 Not Found` |

Campos inválidos ou ausentes são rejeitados com `400 Bad Request`. Não é
permitido excluir cliente ou produto que ainda esteja referenciado por pedido;
nesse caso, a API responde `409 Conflict`. Exclua primeiro o pedido.

### 3.3 Exemplos de requisição

Criação do cliente — substituir o nome pelo nome do aluno seguido do RU:

```json
{
  "nome": "Thiago de Carvalho Nascimento5173262",
  "clienteDesde": "2026-11-15"
}
```

Criação do produto:

```json
{
  "nome": "Baozi de carne",
  "preco": 8.50,
  "estoque": true
}
```

Criação do pedido — substituir os IDs pelos valores retornados pelas
requisições de criação:

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 2
}
```

## 4. Prints do Postman

As capturas devem mostrar a requisição, o endpoint, o status HTTP e os dados
retornados. Manter visíveis o nome do cliente com RU, o produto e a quantidade.

### Ordem sugerida das requisições

1. `POST /api/clientes` — usar o payload de cliente acima e anotar o `id`.
2. `POST /api/produtos` — usar o payload do Baozi de carne e anotar o `id`.
3. `POST /api/pedidos` — informar os IDs retornados e `quantidade: 2`.
4. `GET /api/clientes`, `GET /api/produtos` e `GET /api/pedidos` — comprovar as listagens.
5. `GET /api/clientes/{id}`, `GET /api/produtos/{id}` e
   `GET /api/pedidos/{id}` — usar os IDs criados.
6. `PUT /api/clientes/{id}`, `PUT /api/produtos/{id}` e
   `PUT /api/pedidos/{id}` — manter os dados do cenário e comprovar as
   atualizações.
7. `DELETE /api/pedidos/{id}`, `DELETE /api/produtos/{id}` e
   `DELETE /api/clientes/{id}` — excluir nessa ordem para respeitar as
   referências do pedido.

### Resultado geral da execução

O Runner mostra a execução da coleção completa e o resultado das verificações.

![Resumo da execução no Postman](postman-evidence/runner-result.png)

### Criação dos registros

![POST de cliente com nome, RU e data de cadastro](postman-evidence/01-post-cliente.png)

![POST de produto com nome, preço e estoque](postman-evidence/02-post-produto.png)

![POST de pedido com os IDs relacionados e quantidade 2](postman-evidence/03-post-pedido.png)

### Listagem geral

![GET da lista de clientes](postman-evidence/04-get-clientes.png)

![GET da lista de produtos](postman-evidence/05-get-produtos.png)

![GET da lista de pedidos](postman-evidence/06-get-pedidos.png)

### Consulta por ID

![GET do cliente por ID](postman-evidence/07-get-cliente-id.png)

![GET do produto por ID](postman-evidence/08-get-produto-id.png)

![GET do pedido por ID](postman-evidence/09-get-pedido-id.png)

### Atualização

![PUT de cliente com data de cadastro 15-11-2026](postman-evidence/10-put-cliente.png)

![PUT de produto](postman-evidence/11-put-produto.png)

![PUT de pedido](postman-evidence/12-put-pedido.png)

### Exclusão

![DELETE do pedido](postman-evidence/13-delete-pedido.png)

![DELETE do produto](postman-evidence/14-delete-produto.png)

![DELETE do cliente](postman-evidence/15-delete-cliente.png)

## 5. Link do repositório (GitHub ou similar) contendo o projeto (código fonte)

**[baozi-store-api — GitHub](https://github.com/TCN-Carvalho/baozi-store-api)**
