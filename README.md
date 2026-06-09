# 🛰️ Sentinela — Monitoramento de Desastres por Satélite

**Global Solution 2026/1 · Engenharia de Software · FIAP**

Tema: **Soluções para o desafio da Indústria Espacial.**

O **Sentinela** conecta a economia espacial a um problema real na Terra: usa
**dados de observação da Terra por satélite** (NASA / ESA / Disaster Charter),
combinados a **sensores IoT** em campo, para monitorar e prever desastres
naturais (enchentes, deslizamentos, incêndios) e coordenar a resposta — alertas,
abrigos e voluntários.

> **ODS relacionados:** 9 (Indústria e inovação), 11 (Cidades sustentáveis),
> 13 (Ação climática).

---

## 📦 Estrutura do repositório

```
Sentinela/
├── app/                      → Front-end mobile (Android · Kotlin · Compose)   [Parte 4]
├── api/                      → API REST (Java · Spring Boot · H2)              [Parte 2 e 5]
├── iot/                      → Simulador de sensores IoT (Python)              [Parte 6]
├── sentinela_banco.sql   → Modelo relacional + seed + consultas (PostgreSQL) [Parte 1]
└── README.md                 → este arquivo
```

## 🧩 As 6 partes do projeto

| # | Parte | Onde está | Status |
|---|-------|-----------|--------|
| 1 | Modelo de banco de dados | [`sentinela_banco (1).sql`](sentinela_banco%20(1).sql) | ✅ |
| 2 | API REST | [`api/`](api/) | ✅ |
| 3 | Plano de testes | _documento separado_ | ⏳ |
| 4 | Front-end mobile | [`app/`](app/) | ✅ |
| 5 | Segurança | login + hash (app e API) | ✅ |
| 6 | Simulação IoT | [`iot/`](iot/) | ✅ |

---

## 1️⃣ Banco de dados (PostgreSQL)

Modelo relacional com 8 tabelas (`ocorrencia`, `abrigo`, `pessoa_afetada`,
`voluntario`, `voluntario_ocorrencia`, `sensor_iot`, `alerta`, `usuario`),
chaves, índices, dados de exemplo e 7 consultas de simulação.

```bash
# Opção com Docker (recomendado)
docker run -d --name sentinela_pg -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=sentinela postgres:16
docker cp "sentinela_banco.sql" sentinela_pg:/tmp/banco.sql
docker exec sentinela_pg psql -U postgres -d sentinela -f /tmp/banco.sql
```

> Observação: a **API** roda em **H2** (banco em memória), de forma independente,
> conforme permitido pelo enunciado (sem necessidade de integração entre as partes).

---

## 2️⃣ API REST (Java · Spring Boot)

Backend em **Java 17 + Spring Boot 3**, arquitetura em camadas
**Controller → Service → Repository**, banco **H2 em memória**, **19 endpoints**
(GET/POST/PUT/DELETE/PATCH) e documentação **Swagger**.

### Pré-requisitos
- JDK 17
- Maven

### Rodar
```bash
cd api
mvn spring-boot:run
```
A API sobe em `http://localhost:8080` e popula o banco automaticamente.

- **Swagger UI:** http://localhost:8080/swagger-ui/index.html
- **Console H2:** http://localhost:8080/h2-console (URL `jdbc:h2:mem:sentinela`, user `sa`)

### Exemplo
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@sentinela.com","senha":"sentinela123"}'
```

Detalhes e tabela completa de endpoints: [`api/README.md`](api/README.md).

---

## 3️⃣ Front-end mobile (Android · Kotlin · Jetpack Compose)

App com **5 telas**: Login, Mapa (mapa real OpenStreetMap + sensores + indicadores),
Abrigos, Alertas e Perfil. Navegação por barra inferior. Dados mockados.

### Opção A — Android Studio (mais simples)

**Pré-requisito:** ter o [Android Studio](https://developer.android.com/studio)
instalado (ele já vem com o JDK e o Gradle necessários).

1. **Abrir o projeto**
   - Abra o Android Studio → **File ▸ Open**.
   - Selecione a **pasta raiz do projeto** (a que contém `settings.gradle.kts`)
     e clique em **OK**. _Não_ abra a subpasta `app/` sozinha.

2. **Aguardar o Gradle sincronizar**
   - Na primeira abertura o Android Studio baixa o Gradle 9.3.1 e as
     dependências (pode levar alguns minutos). Acompanhe a barra inferior
     **"Gradle Sync"**.
   - Se aparecer um aviso para instalar o **SDK Platform 36 / Build-Tools**,
     clique no link **"Install missing SDK package(s)"** e aceite a licença.
   - O arquivo `local.properties` é criado automaticamente apontando para o
     seu Android SDK. (Se der erro de SDK, vá em **Settings ▸ Languages &
     Frameworks ▸ Android SDK** e instale a **API 36**.)

3. **Escolher onde rodar** (um dos dois)
   - **Emulador:** abra o **Device Manager** (ícone de celular na barra
     lateral direita) ▸ **Create Device** ▸ escolha um modelo (ex.: Pixel 7) ▸
     selecione uma imagem do sistema **API 36** ▸ **Finish**.
   - **Celular físico:** ative **Opções do desenvolvedor ▸ Depuração USB** no
     aparelho e conecte via USB.

4. **Rodar o app**
   - Na barra superior, deixe selecionado o módulo **`app`** e o device desejado.
   - Clique no botão **▶ Run** (ou pressione **Shift + F10**).
   - O Android Studio compila, instala e abre o app automaticamente.

5. **Entrar** com as credenciais de demonstração (abaixo).

> 💡 Para trocar a tela inicial durante o desenvolvimento, edite o
> `MainActivity.kt`. Após mudar o código, basta clicar em **▶ Run** de novo.

### Opção B — Linha de comando
Pré-requisitos: **JDK 17**, **Android SDK** (platform 36.1, build-tools, emulador).
Ajuste o `local.properties` apontando para o seu SDK:
```properties
sdk.dir=/caminho/para/Android/sdk
```
Depois:
```bash
# subir um emulador previamente criado
emulator -avd <nome_do_avd> &

# compilar, instalar e abrir
./gradlew installDebug
adb shell am start -n br.com.sentinela/.MainActivity
```

### Login de demonstração
```
e-mail: admin@sentinela.com
senha:  sentinela123
```

---

## 6️⃣ Simulação de sensores IoT (Python)

Simula dispositivos de campo que medem **nível de água (%)**, **fumaça (ppm)** e
**precipitação (mm/h)**. A cada ciclo gera leituras e as envia para a API
(`PATCH /api/sensores/{id}/leitura`), atualizando o painel de monitoramento.
Leituras acima do limiar crítico disparam um **alerta**.

### Rodar (com a API no ar)
```bash
cd iot
python3 simulador_sensores.py --ciclos 5 --intervalo 2
```

### Rodar sem a API (apenas gera JSON)
```bash
python3 simulador_sensores.py --offline
```

Gera o arquivo `leituras.json` com todas as leituras (evidência). Detalhes da
lógica (qual sensor, o que mede, limiares) estão no cabeçalho do
[`iot/simulador_sensores.py`](iot/simulador_sensores.py).

**Fluxo de integração:** `sensor IoT → PATCH /api/sensores/{id}/leitura → API (H2) → painel do app`.

---

## 🔒 Segurança aplicada (Parte 5)

- **Hash de senha**: o app usa SHA-256 (+ salt) e a API usa **BCrypt** — em nenhum
  caso a senha é armazenada ou trafegada em texto puro.
- **Senha nunca exposta** nas respostas JSON da API.
- **Validação de entrada** (Bean Validation na API; validação de e-mail/campos no app),
  com retorno HTTP 400 detalhado por campo.

---

## 🛠️ Stack

| Camada | Tecnologias |
|--------|-------------|
| Mobile | Kotlin, Jetpack Compose, Material 3, osmdroid (OpenStreetMap) |
| Backend | Java 17, Spring Boot 3, Spring Data JPA, H2, springdoc (Swagger), BCrypt |
| Banco | PostgreSQL 16 |
| IoT | Python 3 (biblioteca padrão) |

---

## 👥 Equipe

> Preencher com nome e RM de cada integrante.

- Nome — RM
- Nome — RM
