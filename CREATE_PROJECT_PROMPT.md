I'd like to create a new Quarkus application in the fruit domain according to the following requirements.
Please follow all Quarkus best practices.

**NOTE:** Don't make any assumptions. If anything is ambiguous or you don't know how to do something, please ask for clarification. I'm an experienced Quarkus developer, therefore I will know if something isn't correct.

Please create necessary placeholder files/classes.

## Things I want to be able to do
- Define a Jakarta-RS RESTful interface using Jackson for json marshalling
- Use JPA to persist entities into a PostgreSQL database
- Serve OpenAPI documentation
- Interact with the `qwen3:4b` AI model inside ollama
    - Generate funny facts about a given fruit
- Have production-ready observability (traces/logs/metrics)
- Be able to test things

## Hard requirements
- Maven build tool with maven wrapper
- Java 25
- Project name: quarkus-demo

## Implementation details
- `Fruit` domain object
    - id
    - name (always required)
    - description (optional)
- RESTful interfaces that serve json with the following endpoints:
    - `/fruits`: Returns all fruits (GET) or adds a fruit (POST)
    - `/fruits/{name}`: Returns a fruit by name or 404 if no such fruit exists
    - `/fun-facts/{name}`: Returns a fun fact about a fruit
- JPA persistence layer supporting necessary operations
    - For dev & testing, create some pre-seeded/hard-coded data
    - Use validation on entities
- The AI interaction only needs the fruit name. It should be able to look up all the fruit details with a tool access
- Separate the concerns/classes by function

## Testing
- Ensure there are tests of the REST interface and any persistence methods you create
