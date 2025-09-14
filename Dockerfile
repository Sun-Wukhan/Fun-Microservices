# ---------- Stage 1: Build ----------
# Use Maven with JDK 21 to compile and package the app
FROM maven:3.9.8-eclipse-temurin-21 AS build

# Set working directory
WORKDIR /app

# Copy pom.xml first (so Docker can cache dependencies separately)
COPY pom.xml .

# Download dependencies (caches them if pom.xml hasn’t changed)
RUN mvn dependency:go-offline -B

# Copy the source code
COPY src ./src

# Package the application (skip tests for faster builds here)
RUN mvn clean package -DskipTests


# ---------- Stage 2: Runtime ----------
# Use a smaller JDK image for running only
FROM eclipse-temurin:21-jre

# Set working directory
WORKDIR /app

# Copy the fat JAR from the build stage
COPY --from=build /app/target/sourcr-0.0.1-SNAPSHOT.jar app.jar

# Create a dedicated non-root user (good security practice)
RUN addgroup --system appgroup && adduser --system appuser --ingroup appgroup
USER appuser

# Expose app port
EXPOSE 8080

# Start the app
ENTRYPOINT ["java", "-jar", "app.jar"]
