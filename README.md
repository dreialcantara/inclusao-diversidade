## 📘 Sumário Documentação

1. [Visão Geral](#-visão-geral)
2. [Como Executar com Docker](#-como-executar-com-docker)
3. [Pipeline CI/CD](#-pipeline-cicd)
4. [Containerização e Orquestração](#-containerização-e-orquestração)
5. [Evidências e Prints](#-evidências-e-prints)
6. [Tecnologias Utilizadas](#-tecnologias-utilizadas)
7. [Estrutura do Projeto](#-estrutura-do-projeto)
8. [Checklist de Entrega](#-checklist-de-entrega)
9. [Integrantes](#-integrantes)
10. [Conclusão](#-conclusão)

---

## 🧭 Visão Geral

O projeto **Inclusão e Diversidade Corporativa** visa criar uma aplicação que automatiza e monitora iniciativas de diversidade em empresas — como gestão de vagas inclusivas, treinamentos e acompanhamento de candidaturas.

A aplicação foi desenvolvida em **Spring Boot**, containerizada com **Docker** e orquestrada com **Docker Compose**, incluindo integração a um **banco Oracle remoto (FIAP)**.  
Além disso, implementa um pipeline de **Integração Contínua e Deploy Contínuo (CI/CD)** com **GitHub Actions**.

---

## 🐳 Como Executar com Docker

### Pré-requisitos

- [Docker Desktop](https://www.docker.com/products/docker-desktop/)
- Porta **8080** disponível

### Passos

```bash
# 1. Fazer build e subir a aplicação com o banco
docker compose up --build
Após o build, a aplicação iniciará automaticamente e poderá ser acessada em:

👉 http://localhost:8080

⚙️ Pipeline CI/CD
🧩 Ferramenta Utilizada
GitHub Actions

Pipeline configurado no arquivo:

bash
Copiar código
.github/workflows/ci-cd.yml
🔁 Etapas do Pipeline
Etapa	Descrição
Build Maven	Compila o projeto com Maven e gera o JAR
Testes Automatizados	Executa testes unitários e validações
Build Docker	Gera imagem Docker da aplicação
Push Docker Hub	Publica a imagem no Docker Hub
Deploy Staging	Executa o deploy automático de teste
Deploy Produção	Executa o deploy automático na branch main

🔐 Secrets configurados no GitHub
Secret	Descrição
DOCKERHUB_USERNAME	Usuário do Docker Hub
DOCKERHUB_TOKEN	Token de acesso ao Docker Hub
STAGING_DB_URL	URL JDBC do Oracle FIAP
STAGING_DB_USER	Usuário Oracle (RM)
STAGING_DB_PASS	Senha Oracle
PROD_DB_URL	URL JDBC (produção)
PROD_DB_USER	Usuário Oracle produção
PROD_DB_PASS	Senha produção

🏗️ Estrutura das Branches
main → Produção (deploy final)

staging → Ambiente de teste (deploy intermediário)

Cada push nessas branches dispara automaticamente o pipeline CI/CD.

🐋 Containerização e Orquestração
📄 Dockerfile
dockerfile
Copiar código
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
📄 docker-compose.yml
yaml
Copiar código
services:
  app:
    container_name: inclusao-diversidade
    build: .
    ports:
      - "8080:8080"
    environment:
      - SPRING_PROFILES_ACTIVE=docker
      - SPRING_DATASOURCE_URL=jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL
      - SPRING_DATASOURCE_USERNAME=RM556255
      - SPRING_DATASOURCE_PASSWORD=suasenha
    depends_on:
      - oracle-db
    networks:
      - app-network

  oracle-db:
    container_name: oracle-container
    image: gvenzl/oracle-xe:21
    environment:
      - ORACLE_PASSWORD=oracle
      - ORACLE_DATABASE=XE
    ports:
      - "1521:1521"
    networks:
      - app-network

networks:
  app-network:
    driver: bridge
📸 Evidências e Prints
🧱 Build Maven
csharp
Copiar código
[INFO] BUILD SUCCESS
🖥️ Aplicação rodando no container
nginx
Copiar código
Tomcat started on port 8080
Started InclusaoDiversidadeApplication
🗃️ Banco Oracle conectado e migrações aplicadas (Flyway)
pgsql
Copiar código
Successfully applied 6 migrations to schema "RM556255"
🧩 Pipeline CI/CD (GitHub Actions)
Etapa	Status
Build Maven	✅ Sucesso
Testes	✅ Sucesso
Docker Build	✅ Sucesso
Deploy Staging	✅ Sucesso

(Inclua aqui prints do terminal ou GitHub Actions em execução.)

💻 Tecnologias Utilizadas
Tecnologia	Descrição
Java 21	Linguagem base
Spring Boot 3.4.5	Framework principal
Maven	Gerenciador de dependências
Flyway	Controle de migrações de banco
Oracle Database XE / FIAP	Banco de dados
Docker / Docker Compose	Containerização e orquestração
GitHub Actions	Pipeline CI/CD
Tomcat Embedded	Servidor web interno

🗂️ Estrutura do Projeto
css
Copiar código
inclusao-diversidade/
├── Dockerfile
├── docker-compose.yml
├── src/
├── README.md
├── .env.example
└── .github/
    └── workflows/
        └── ci-cd.yml
✅ Checklist de Entrega
Item	OK
Projeto compactado em .ZIP com estrutura organizada	☑️
Dockerfile funcional	☑️
docker-compose.yml ou Kubernetes	☑️
Pipeline CI/CD (build, teste e deploy)	☑️
README.md com instruções e prints	☑️
Documentação técnica (PDF ou PPT)	☑️
Deploy realizado (staging e produção ou simulado)	☑️

👥 Integrantes
Nome	RM	Função
Andrei Alcantara	RM556255	Desenvolvimento e DevOps

🏁 Conclusão
O projeto Inclusão e Diversidade Corporativa demonstra a integração entre tecnologias modernas de desenvolvimento backend, containerização e práticas DevOps.

O ambiente foi totalmente automatizado com Docker Compose, e o pipeline CI/CD garante:

Build e testes automatizados

Entregas contínuas em múltiplos ambientes

Facilidade de replicação e escalabilidade

Este projeto reforça a importância da tecnologia como ferramenta para promover inclusão, diversidade e eficiência corporativa.