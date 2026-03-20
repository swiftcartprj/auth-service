# Use OpenJDK 17
FROM eclipse-temurin:17-jdk-alpine

# Install Maven
RUN apk add --no-cache maven bash

# Set working directory
WORKDIR /app

# Copy project files
COPY pom.xml .
COPY src ./src

# Build the Spring Boot app
RUN mvn package -DskipTests

# Expose port
EXPOSE 8080

# Run the jar (adjust the name)
CMD ["java", "-jar", "target/auth-service-0.0.1-SNAPSHOT.jar"]