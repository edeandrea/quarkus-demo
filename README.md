# Quarkus Fruit Demo

A Quarkus application for managing fruits with AI-powered fun fact generation. Built with Java 25, it provides a REST API for CRUD operations on fruits (persisted to PostgreSQL via JPA/Panache) and integrates with Ollama's `qwen3:4b` model to generate funny facts using LangChain4j tool calling.

## Features

- RESTful fruit management (list, create, find by name)
- JPA persistence with PostgreSQL via Hibernate ORM Panache (repository pattern)
- AI-powered fun fact generation using Ollama with tool access to fruit data
- Bean Validation on entities
- OpenAPI documentation with Swagger UI

## Endpoints

| Method | Path                  | Description                          |
|--------|-----------------------|--------------------------------------|
| GET    | `/fruits`             | List all fruits                      |
| POST   | `/fruits`             | Create a new fruit                   |
| GET    | `/fruits/{name}`      | Get a fruit by name (404 if missing) |
| GET    | `/fun-facts/{fruitName}` | Generate a funny AI fact about a fruit |

### OpenAPI

- Spec: http://localhost:8080/q/openapi
- Swagger UI: http://localhost:8080/q/swagger-ui

## Prerequisites

- Java 25+
- Maven 3.9+ (wrapper included)
- Docker or Podman (for Dev Services PostgreSQL)
- Ollama running locally with `qwen3:4b` model, or Docker/Podman for Dev Services to start it automatically

## Running in dev mode

```shell
./mvnw quarkus:dev
```

Dev Services automatically starts PostgreSQL and detects the local Ollama instance. The database is seeded with 5 fruits (Apple, Banana, Cherry, Mango, Pineapple).

Dev UI is available at http://localhost:8080/q/dev/.

## Running tests

```shell
./mvnw test
```

Tests use `@QuarkusTest` with Dev Services for both PostgreSQL and Ollama.

## Packaging

```shell
./mvnw package
java -jar target/quarkus-app/quarkus-run.jar
```

## Related Guides

- [REST Jackson](https://quarkus.io/guides/rest#json-serialisation) -- Jackson serialization for Quarkus REST
- [Hibernate ORM with Panache](https://quarkus.io/guides/hibernate-orm-panache) -- Simplified JPA data access with repository pattern
- [Hibernate Validator](https://quarkus.io/guides/validation) -- Bean Validation with Jakarta Validation annotations
- [SmallRye OpenAPI](https://quarkus.io/guides/openapi-swaggerui) -- OpenAPI spec generation and Swagger UI
- [JDBC PostgreSQL](https://quarkus.io/guides/datasource) -- PostgreSQL database connectivity
- [LangChain4j Ollama](https://docs.quarkiverse.io/quarkus-langchain4j/dev/guide-ollama.html) -- Ollama integration with LangChain4j
- [LangChain4j Function Calling](https://docs.quarkiverse.io/quarkus-langchain4j/dev/function-calling.html) -- AI tool/function calling
