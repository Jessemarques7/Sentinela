# Sentinela API

API REST do **Sentinela** — sistema de monitoramento e prevenção de desastres
(Parte 2 da Global Solution). Backend em **Java 17 + Spring Boot 3**, banco **H2 em
memória**, arquitetura em camadas e documentação via **Swagger**.

## Tecnologias

- Java 17 · Spring Boot 3.3.5
- Spring Web · Spring Data JPA · Bean Validation
- H2 (banco em memória — recriado a cada inicialização)
- springdoc-openapi (Swagger UI)
- BCrypt (hash de senha)

## Arquitetura em camadas

```
controller/   → recebe as requisições HTTP (REST)
service/      → regras de negócio
repository/   → acesso a dados (Spring Data JPA)
model/        → entidades (Ocorrencia, Abrigo, SensorIot, Usuario)
config/       → Swagger, seeder de dados, tratamento de erros
```

## Como executar

Pré-requisitos: **JDK 17** e **Maven**.

```bash
cd api
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`. O banco H2 é populado automaticamente
com dados de exemplo na inicialização (ver `config/DataSeeder.java`).

### Links úteis

- **Swagger UI:** http://localhost:8080/swagger-ui/index.html
- **OpenAPI (JSON):** http://localhost:8080/v3/api-docs
- **Console H2:** http://localhost:8080/h2-console
  (JDBC URL: `jdbc:h2:mem:sentinela`, user `sa`, sem senha)

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| POST   | `/api/auth/login`            | Login (verifica senha por hash BCrypt) |
| GET    | `/api/ocorrencias`           | Lista ocorrências |
| GET    | `/api/ocorrencias/{id}`      | Busca ocorrência por ID |
| POST   | `/api/ocorrencias`           | Cria ocorrência |
| PUT    | `/api/ocorrencias/{id}`      | Atualiza ocorrência |
| DELETE | `/api/ocorrencias/{id}`      | Remove ocorrência |
| GET    | `/api/abrigos`               | Lista abrigos |
| GET    | `/api/abrigos/{id}`          | Busca abrigo por ID |
| POST   | `/api/abrigos`               | Cria abrigo |
| PUT    | `/api/abrigos/{id}`          | Atualiza abrigo |
| DELETE | `/api/abrigos/{id}`          | Remove abrigo |
| GET    | `/api/sensores`              | Lista sensores IoT |
| GET    | `/api/sensores/{id}`         | Busca sensor por ID |
| POST   | `/api/sensores`              | Cadastra sensor |
| PUT    | `/api/sensores/{id}`         | Atualiza sensor |
| PATCH  | `/api/sensores/{id}/leitura` | Registra nova leitura (simulação IoT) |
| DELETE | `/api/sensores/{id}`         | Remove sensor |
| GET    | `/api/usuarios`              | Lista usuários (sem expor o hash) |
| POST   | `/api/usuarios`              | Cadastra usuário (senha vira hash BCrypt) |

## Exemplos (curl)

```bash
# Login (credenciais de demonstração)
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@sentinela.com","senha":"sentinela123"}'

# Criar ocorrência
curl -X POST http://localhost:8080/api/ocorrencias \
  -H "Content-Type: application/json" \
  -d '{"tipo":"deslizamento","nivelRisco":"alto","latitude":-23.65,"longitude":-46.62,"cidade":"São Paulo"}'

# Atualizar a leitura de um sensor (simulação IoT)
curl -X PATCH "http://localhost:8080/api/sensores/1/leitura?valor=91.5"
```

## Segurança aplicada

- Senhas nunca são armazenadas em texto puro — apenas o **hash BCrypt**.
- O hash da senha **nunca** é retornado nas respostas JSON.
- **Validação de entrada** (Bean Validation) com retorno 400 detalhado por campo.

## Credenciais de demonstração

```
e-mail: admin@sentinela.com
senha:  sentinela123
```
