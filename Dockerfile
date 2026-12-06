# syntax=docker/dockerfile:1

# ---------- Etapa 1: compilacion ----------
# Imagenes base desde ECR Public: evita el limite de descargas de Docker Hub
# en CodeBuild / GitHub Actions.
FROM public.ecr.aws/docker/library/maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build

# Primero solo el pom: la capa de dependencias se reutiliza mientras no cambie.
COPY pom.xml .
RUN --mount=type=cache,target=/root/.m2 mvn -B -q dependency:go-offline

COPY src ./src
RUN --mount=type=cache,target=/root/.m2 mvn -B -q clean package -DskipTests

# ---------- Etapa 2: ejecucion ----------
FROM public.ecr.aws/docker/library/eclipse-temurin:21-jre
WORKDIR /app

# Usuario sin privilegios
RUN groupadd --system app && useradd --system --gid app --no-create-home app

COPY --from=build --chown=app:app /build/target/ms-saludo-*.jar app.jar

USER app
EXPOSE 8081

# La JVM ajusta el heap a la memoria asignada a la tarea de ECS.
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75.0 -XX:+ExitOnOutOfMemoryError"

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
