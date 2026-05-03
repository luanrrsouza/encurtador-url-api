# Encurtador de URL API

API REST desenvolvida com Java e Spring Boot para encurtamento de URLs.

O projeto permite cadastrar uma URL original, gerar um código curto único, salvar as informações em banco de dados e redirecionar o usuário para a URL original ao acessar o código gerado.

Este projeto foi desenvolvido com foco em estudo de Spring Boot, JPA, arquitetura em camadas, criação de endpoints REST, uso de Repository, Service, Controller e manipulação de `Optional`.
## Funcionalidades

- Encurtar URLs originais
- Gerar códigos curtos aleatórios
- Verificar se o código curto já existe antes de salvar
- Salvar URLs no banco de dados
- Buscar URL original a partir do código curto
- Redirecionar para a URL original
- Trabalhar com data de expiração da URL
- Remover URLs expiradas


## Tecnologias utilizadas

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok
- Maven
- Git e GitHub


## Como rodar o projeto localmente

Clone o repositório:

```bash
git clone https://github.com/luanrrsouza/encurtador-url-api.git
```

Entre na pasta do projeto:

```bash
cd encurtador-url-api
```

Execute o projeto com Maven Wrapper:

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

A aplicação será iniciada em:

```text
http://localhost:8080
```