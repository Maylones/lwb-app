# LibWiki — Backend API

API REST do **LibWiki**, desenvolvida em Java 21 e Spring Boot, para centralizar o conhecimento de sistemas legados por meio do histórico de repositórios Git e de anotações manuais.

O projeto foi desenvolvido durante a **Hack Week**, utilizando arquitetura serverless na AWS e repositórios open-source para demonstração.

## Funcionalidades

- **Busca unificada (`GET /search`):** Pesquisa em commits, arquivos e anotações.
- **Histórico e especialistas (`GET /file/history`):** Consulta o histórico de alterações e identifica os principais contribuidores de cada arquivo.
- **Análise de co-alteração (`GET /file/related`):** Identifica arquivos frequentemente modificados em conjunto.
- **Anotações (`POST /notes`):** Registra regras de negócio e informações técnicas manualmente.

## Tecnologias

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Validation
- SpringDoc OpenAPI (Swagger UI)
- Maven
- AWS Serverless

## Estrutura do Projeto

```text
src/main/java/com/libwiki/backend/
├── config/          # Configurações
├── controller/      # Endpoints REST
├── dto/             # Objetos de transferência de dados
├── model/           # Entidades JPA
├── repository/      # Acesso ao banco de dados
└── service/         # Regras de negócio
```

## Documentação

A documentação dos endpoints está disponível via **Swagger UI**, por meio da integração com SpringDoc OpenAPI.

---

**LibWiki** — Preservando o conhecimento e facilitando a manutenção de sistemas legados.
