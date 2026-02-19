# Auth API Java

API profissional de autenticação.

## Tecnologias
- Java 21
- Spring Boot
- Spring Security
- JWT (Access + Refresh)
- SQLite
- Swagger
- Docker

## Autenticação
JWT com roles:
- ADMIN
- USER

## Funcionalidades
- Login seguro
- Refresh token
- Seed admin automático
- Documentação Swagger

## Rodar com Docker
docker build -t petshop-api .
docker run -p 8080:8080 petshop-api

## Swagger
http://localhost:8080/swagger-ui.html

## Admin padrão teste
login: admin@email.com  
senha: admin123
