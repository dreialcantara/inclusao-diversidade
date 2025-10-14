# Projeto - Cidades ESGInteligentes

Aplicação backend em Spring Boot para acompanhar iniciativas ESG nas cidades, proporcionando relatórios e indicadores sobre diversidade e inclusão corporativa. O projeto está containerizado com Docker, orquestrado com Docker Compose e automatizado por um pipeline de CI/CD no GitHub Actions.

---

## Como executar localmente com Docker

### Pré-requisitos
- Docker Desktop instalado
- Porta `8080` disponível

### Passo a passo
1. Copie o arquivo de exemplo de variáveis e preencha com seus dados:
   ```bash
   cp .env.example .env
   ```
2. Atualize `.env` com as credenciais corretas do banco.
3. Construa e suba os containers:
   ```bash
   docker compose up --build
   ```
4. Após o build, a API ficará disponível em `http://localhost:8080`.

Para encerrar os containers:
```bash
docker compose down
```

---

## Pipeline CI/CD
- **Ferramenta:** GitHub Actions (`.github/workflows/ci-cd.yml`).
- **Disparo:** todo push ou pull request nas branches `main` e `staging`.
- **Etapas principais:**
  1. Build Maven (`./mvnw clean package -DskipTests`);
  2. Testes automatizados (`./mvnw test`);
  3. Build da imagem Docker;
  4. Push da imagem para o Docker Hub (`${{ secrets.DOCKERHUB_USERNAME }}/inclusao-diversidade:latest`);
  5. Deploy automático em staging (branch `staging`);
  6. Deploy automático em produção (branch `main`).
- **Secrets necessários:** credenciais do Docker Hub e URLs/usuários/senhas dos bancos de Staging e Produção (`STAGING_DB_URL`, `STAGING_DB_USER`, `STAGING_DB_PASS`, `PROD_DB_URL`, `PROD_DB_USER`, `PROD_DB_PASS`).

Assim que o pipeline completa, o artefato `.jar` fica disponível em “Actions → Artifacts” e a imagem Docker é publicada para os ambientes.

---

## Containerização

### Dockerfile
```Dockerfile
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY pom.xml ./
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","/app/app.jar"]
```
- **Estratégia:** build multi-stage reduz o tamanho final da imagem, separando dependências de build do runtime.
- **Cache eficiente:** o `pom.xml` é copiado antes do `src/`, permitindo reaproveitar o cache de dependências Maven.
- **Runtime enxuto:** segunda etapa usa apenas o JRE, expondo a porta 8080 e executando o JAR final.

### docker-compose.yml
```yaml
services:
  app:
    build: .
    container_name: inclusao-diversidade
    ports:
      - "8080:8080"
    env_file:
      - .env
    environment:
      - SPRING_PROFILES_ACTIVE=docker
    volumes:
      - app-data:/app/logs
    networks:
      - app-network

volumes:
  app-data:

networks:
  app-network:
    driver: bridge
```
- Carrega automaticamente as variáveis definidas em `.env`.
- Monta volume `app-data` para logs persistentes.
- Mantém a rede isolada para expansão futura (banco de dados, observabilidade etc.).

---

## Prints do funcionamento
- ![Aplicação rodando via Docker](docs/prints/app-container.svg)
- ![Pipeline CI/CD no GitHub Actions](docs/prints/pipeline-ci-cd.svg)
- ![Deploy em staging e produção](docs/prints/deploy-ambientes.svg)

---

## Tecnologias utilizadas
- Java 21 + Spring Boot 3
- Maven
- Oracle Database (FIAP) + Flyway
- Docker e Docker Compose
- GitHub Actions (CI/CD)
- Tomcat Embedded
