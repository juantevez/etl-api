# STAGE 1: Build con Maven + JDK 17
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /build
COPY pom.xml .
# Descargar dependencias primero (mejora caché de Docker)
RUN mvn dependency:go-offline -B
COPY src ./src
# Compilar y empaquetar (sin tests)
RUN mvn clean package -DskipTests -B

# STAGE 2: Runtime con JRE 17 minimal
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
# Crear directorio para uploads (requerido por la app ETL)
RUN mkdir -p /app/uploads
# Copiar JAR generado (usa wildcard para evitar problemas de nombre)
COPY --from=build /build/target/*.jar app.jar
# Puerto de la aplicación
EXPOSE 8080
# Variables de entorno recomendadas
ENV TZ=America/Argentina/Buenos_Aires \
    JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"
# Health check (requiere curl - instalado en jammy base)
HEALTHCHECK --interval=30s --timeout=5s --start-period=60s --retries=3 \
  CMD curl -f http://localhost:8080/actuator/health || exit 1
# Ejecutar aplicación
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]