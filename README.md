# banque-microservice

TP1 — Micro service bancaire (gestion des comptes).

Reprise de la démarche de la vidéo de Mohamed Youssfi : créer un micro-service
Spring Boot qui permet de gérer des comptes bancaires.

## Stack

- Spring Boot 3.5.3 (Java 17)
- Spring Web (REST)
- Spring Data JPA
- H2 (in-memory database)
- Lombok

## Étapes

1. Projet Spring Boot (Web, Spring Data JPA, H2, Lombok)
2. Entité JPA `Compte`
3. Interface `CompteRepository` (Spring Data)
4. Test de la couche DAO
5. Web service RESTful (gestion des comptes)
6. Test du micro-service avec un client REST (Postman)
7. Documentation Swagger (springdoc-openapi)
8. API RESTful via Spring Data REST + projections
9. DTOs et Mappers
10. Couche Service (métier)
11. Web service GraphQL

## Run

```bash
./mvnw spring-boot:run
```

- H2 console : http://localhost:8081/h2-console
- Swagger UI : http://localhost:8081/swagger-ui.html
- GraphQL : http://localhost:8081/graphql (POST)
