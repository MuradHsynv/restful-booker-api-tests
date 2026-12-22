# Restful-Booker API tests

[![API tests](https://github.com/MuradHsynv/restful-booker-api-tests/actions/workflows/tests.yml/badge.svg)](https://github.com/MuradHsynv/restful-booker-api-tests/actions/workflows/tests.yml)

API test automation in Java for the public practice API [Restful-Booker](https://restful-booker.herokuapp.com/apidoc/index.html).

## Stack
Java 21 · REST Assured · JUnit 5 · JSON Schema validation · Maven · GitHub Actions

## Coverage
- Health check
- Create a booking and read it back, with schema validation
- Search by last name
- Unknown booking returns 404
- Update and delete are rejected without a token

## Run
```bash
mvn test
# against another host
mvn test -DbaseUrl=http://localhost:3001
```
