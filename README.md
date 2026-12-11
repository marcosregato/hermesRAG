# HermesRAG

API desenvolvida em Java com Spring Boot para aplicar conceitos de Retrieval-Augmented Generation (RAG), utilizando Ollama para modelos de IA e PGvector para armazenamento de embeddings.

## Tecnologias

- Java 25
- Spring Boot 4
- Spring AI
- Ollama
- PostgreSQL com PGvector
- Apache Tika
- SpringDoc OpenAPI
- Maven
- H2 para testes

## Estrutura do projeto

```text
src/main/java/com/br/hermesRAG/
├── controller/  # Endpoints HTTP
├── service/     # Regras de negócio
├── repository/  # Acesso a dados
├── dto/         # Objetos de entrada e saída
├── domain/      # Entidades e modelos do domínio
└── HermesRagApplication.java
```

## Pré-requisitos

- JDK 25
- Maven 3.9 ou superior
- Ollama
- PostgreSQL com a extensão PGvector

## Instalação do Ollama

No Ubuntu ou Debian:

```bash
sudo apt update
sudo apt install -y curl
curl -fsSL https://ollama.com/install.sh | sh
```

Confirme que o serviço está ativo:

```bash
systemctl status ollama
```

Baixe os modelos utilizados pelo projeto:

```bash
ollama pull llama3.2:3b
ollama pull nomic-embed-text
```

Comandos úteis:

```bash
ollama list
ollama run llama3.2:3b
ollama ps
```

## Executando o projeto

Execute a aplicação com o Maven Wrapper:

```bash
./mvnw spring-boot:run
```

No Windows:

```powershell
mvnw.cmd spring-boot:run
```

## Testes

```bash
./mvnw test
```

Os testes utilizam o banco H2 em memória.

## Documentação da API

Após iniciar a aplicação:

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
