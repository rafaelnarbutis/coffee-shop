# Coffee Shop API

API reativa para gerenciamento de produtos e registro de compras de uma cafeteria. A aplicação foi construída com **Java 21**, **Spring Boot WebFlux**, **Spring Data R2DBC**, **PostgreSQL**, **Flyway** e documentação OpenAPI via **springdoc**.

## O que a aplicação faz

A API permite:

- Cadastrar produtos vendidos pela cafeteria.
- Consultar produtos por ID ou por filtros opcionais.
- Atualizar parcialmente preço, status e quantidade em estoque de um produto.
- Registrar compras feitas por funcionários, com cálculo do total e baixa de estoque.
- Expor endpoints de observabilidade pelo Spring Actuator.

## Tecnologias principais

- Java 21
- Spring Boot 4
- Spring WebFlux
- Spring Data R2DBC
- PostgreSQL
- Flyway
- Maven Wrapper
- Testcontainers nos testes

## Pré-requisitos

Antes de rodar localmente, tenha instalado:

- JDK 21+
- Docker, caso queira subir o PostgreSQL local via container
- Git

Não é necessário instalar Maven globalmente, pois o projeto possui Maven Wrapper (`./mvnw`).

## Configuração local

A aplicação usa as configurações abaixo por padrão:

| Item | Valor |
| --- | --- |
| Porta da API | `8080` |
| Banco | `coffee-shop-db` |
| Host PostgreSQL | `localhost` |
| Porta PostgreSQL | `5432` |
| Usuário | `root` |
| Senha | `root` |

Esses valores estão definidos em `src/main/resources/application.yaml`.

## Como rodar localmente

### 1. Clone o repositório

```bash
git clone <url-do-repositorio>
cd coffee-shop
```

### 2. Suba o PostgreSQL

Caso ainda não tenha um PostgreSQL local com as credenciais esperadas, use Docker:

```bash
docker run --name coffee-shop-postgres \
  -e POSTGRES_DB=coffee-shop-db \
  -e POSTGRES_USER=root \
  -e POSTGRES_PASSWORD=root \
  -p 5432:5432 \
  -d postgres:16
```

> Se o container já existir, use `docker start coffee-shop-postgres`.

### 3. Rode a aplicação

```bash
./mvnw spring-boot:run
```

Ao iniciar, o Flyway executa as migrations em `src/main/resources/db/migration` e cria as tabelas `product`, `purchase` e `purchase_detail`.

### 4. Acesse a aplicação

- API: <http://localhost:8080>
- Swagger UI: <http://localhost:8080/swagger-ui.html>
- OpenAPI JSON: <http://localhost:8080/v3/api-docs>
- Actuator: <http://localhost:8080/actuator>

## Como rodar os testes

```bash
./mvnw test
```

Os testes usam Testcontainers, então o Docker precisa estar disponível no ambiente.

## Rotas disponíveis

### Produtos

#### Criar produto

```http
POST /products
Content-Type: application/json
```

Body:

```json
{
  "name": "Cappuccino",
  "price": 12.5,
  "quantity": 20
}
```

Observações:

- O produto é criado inicialmente com status `INACTIVATED`.
- Se já existir um produto com o mesmo nome, a API retorna `409 Conflict`.

Exemplo com cURL:

```bash
curl -X POST http://localhost:8080/products \
  -H 'Content-Type: application/json' \
  -d '{"name":"Cappuccino","price":12.5,"quantity":20}'
```

#### Listar produtos

```http
GET /products
```

Query params opcionais:

| Parâmetro | Descrição | Exemplo |
| --- | --- | --- |
| `status` | Filtra por status do produto. Valores: `ACTIVE` ou `INACTIVATED`. | `ACTIVE` |
| `name` | Filtra por nome do produto. | `Cappuccino` |

Exemplos:

```bash
curl http://localhost:8080/products
curl 'http://localhost:8080/products?status=ACTIVE'
curl 'http://localhost:8080/products?name=Cappuccino'
```

Resposta esperada:

```json
[
  {
    "id": "b3f6e6c7-1f5a-4b4f-8c0b-6c886d68510f",
    "name": "Cappuccino",
    "price": 12.5,
    "status": "ACTIVE",
    "quantity": 20
  }
]
```

#### Buscar produto por ID

```http
GET /products/{id}
```

Exemplo:

```bash
curl http://localhost:8080/products/b3f6e6c7-1f5a-4b4f-8c0b-6c886d68510f
```

Resposta esperada:

```json
{
  "id": "b3f6e6c7-1f5a-4b4f-8c0b-6c886d68510f",
  "name": "Cappuccino",
  "price": 12.5,
  "status": "ACTIVE",
  "quantity": 20
}
```

#### Atualizar parcialmente produto

```http
PATCH /products/{id}
Content-Type: application/json
```

Body:

```json
{
  "price": 13.9,
  "status": "ACTIVE",
  "quantity": 30
}
```

Valores aceitos para `status`:

- `ACTIVE`
- `INACTIVATED`

Exemplo com cURL:

```bash
curl -X PATCH http://localhost:8080/products/b3f6e6c7-1f5a-4b4f-8c0b-6c886d68510f \
  -H 'Content-Type: application/json' \
  -d '{"price":13.9,"status":"ACTIVE","quantity":30}'
```

### Compras

#### Criar compra

```http
POST /purchases
Content-Type: application/json
```

Body:

```json
{
  "employeeName": "Maria",
  "details": [
    {
      "productId": "b3f6e6c7-1f5a-4b4f-8c0b-6c886d68510f",
      "quantity": 2
    }
  ]
}
```

Exemplo com cURL:

```bash
curl -X POST http://localhost:8080/purchases \
  -H 'Content-Type: application/json' \
  -d '{"employeeName":"Maria","details":[{"productId":"b3f6e6c7-1f5a-4b4f-8c0b-6c886d68510f","quantity":2}]}'
```

Observações:

- O produto informado deve existir.
- A compra pode falhar caso não exista estoque suficiente.
- O registro da compra salva o cabeçalho em `purchase` e os itens em `purchase_detail`.

## Respostas de erro

A API retorna erros no formato:

```json
{
  "message": "descrição do erro"
}
```

Principais cenários:

| Cenário | Status HTTP |
| --- | --- |
| Produto já cadastrado | `409 Conflict` |
| Produto não encontrado | `400 Bad Request` |
| Estoque insuficiente | `400 Bad Request` |
| Erros de runtime tratados pela aplicação | `400 Bad Request` |

## Collection do Insomnia

A collection para consumir a API pelo Insomnia está disponível em:

```text
insomnia-collection.json
```

Como importar:

1. Abra o Insomnia.
2. Clique em **Import**.
3. Selecione o arquivo `insomnia-collection.json`.
4. Confirme o ambiente `Local`, que usa `base_url = http://localhost:8080`.
5. Atualize a variável `product_id` após criar ou listar um produto.

## Estrutura do projeto

```text
src/main/java/com/coffee_shop
├── config                    # Configurações de serviços e tratamento global de exceções
├── domain                    # Regras de negócio, modelos, gateways e casos de uso
└── infra/adapters
    ├── in/rest               # Controllers e DTOs HTTP
    └── out/datasource        # Entidades e repositórios R2DBC
```
