# Etapa 1: Compilación
FROM maven:3.10.2-eclipse-temurin-27 AS build

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline

COPY src ./src

RUN mvn clean package -DskipTests

# Etapa 2: Ejecución
FROM eclipse-temurin:27-jre

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

# Copiar las credenciales de Firebase
COPY secrets ./secrets

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]