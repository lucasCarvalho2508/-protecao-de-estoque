# Proteção de Estoque — API

API REST de controle de estoque (produtos, reposição e proteção contra
estoque negativo), feita com **Java 21 + Spring Boot 4.2**, JPA, Flyway
e PostgreSQL. Documentação interativa via **Swagger/OpenAPI**.

## Endpoints principais

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/api/v1/products` | Lista produtos (paginado) |
| `POST` | `/api/v1/products` | Cadastra produto (SKU único) |
| `GET` | `/api/v1/products/{id}` | Busca produto por id |
| `PATCH` | `/api/v1/products/{id}/restock` | Repõe estoque |
| `GET` | `/swagger-ui.html` | Swagger UI para testar |
| `GET` | `/actuator/health` | Saúde da aplicação |

## Rodando local

Requer JDK 21 e um PostgreSQL. Variáveis (ver `.env.example`):
`DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD` — ou as
equivalentes `SPRING_DATASOURCE_URL/USERNAME/PASSWORD`.

```bash
./mvnw spring-boot:run
# Swagger: http://localhost:8080/swagger-ui.html
```

## Deploy no Railway (demo de portfólio)

Esta API roda como **serviço dentro do mesmo projeto Railway das outras
APIs do portfólio**, compartilhando o PostgreSQL do projeto. O
`Dockerfile` na raiz é detectado automaticamente.

Variáveis do serviço (referenciando o serviço Postgres do projeto —
ajuste o nome `Postgres` se o serviço se chamar diferente):

```
SPRING_DATASOURCE_URL=jdbc:postgresql://${{Postgres.PGHOST}}:${{Postgres.PGPORT}}/${{Postgres.PGDATABASE}}
SPRING_DATASOURCE_USERNAME=${{Postgres.PGUSER}}
SPRING_DATASOURCE_PASSWORD=${{Postgres.PGPASSWORD}}
DEMO_SEED=true
```

- `PORT` é injetada pelo Railway; a aplicação já lê `${PORT:8080}`.
- `DEMO_SEED=true` cria 5 produtos **fictícios** (SKUs `DEMO-001` a
  `DEMO-005`) na primeira subida, de forma idempotente. Nunca ligue o
  seed num banco com dado real.
- Gere um domínio público para o serviço e teste em
  `https://<dominio>/swagger-ui.html`: liste os produtos, cadastre um
  novo e faça uma reposição pelo próprio Swagger.
