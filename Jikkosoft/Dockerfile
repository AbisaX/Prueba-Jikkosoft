# ===== Stage 1: build =====
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app


COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN chmod +x mvnw
RUN ./mvnw -q -DskipTests dependency:go-offline

# Copiar el código y compilar
COPY src/ src/
RUN ./mvnw -q -DskipTests package

# ===== Stage 2: run =====
FROM eclipse-temurin:21-jre
WORKDIR /app
# Copia el jar construido
COPY --from=build /app/target/*.jar /app/app.jar

# Puerto por defecto del application.yml
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
