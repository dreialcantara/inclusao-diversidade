# Etapa 1: Build (usa Maven para gerar o .jar)
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copia apenas o pom.xml primeiro (melhora cache de dependências)
COPY pom.xml ./
RUN mvn dependency:go-offline -B

# Copia o código-fonte
COPY src ./src

# Compila o projeto (sem testes)
RUN mvn clean package -DskipTests

# Etapa 2: Runtime (JRE apenas)
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copia o JAR gerado na etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Define a porta que o app expõe
EXPOSE 8080

# Comando padrão
ENTRYPOINT ["java","-jar","/app/app.jar"]
