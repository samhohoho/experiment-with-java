# ---- build stage: JDK 25 + Maven, so no local JDK is needed ----
FROM maven:3-eclipse-temurin-25 AS build
WORKDIR /app

# The project has several classes with main(); pick which one the jar boots.
ARG MAIN_CLASS=lab.performance_experiment.RestConnectionContention

# Download dependencies first so they are cached between code changes
COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY src ./src
RUN mvn -B package -DskipTests -Dstart-class=${MAIN_CLASS}

# ---- run stage: JRE only ----
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
