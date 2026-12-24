
# Java 21 and Maven environment
FROM maven:3.9-eclipse-temurin-21

# Set working directory
WORKDIR /app

# Copy Maven configuration
COPY pom.xml .

# Download project dependencies
RUN mvn -B dependency:go-offline

# Copy source code
COPY src ./src

# Execute API automation tests
CMD ["mvn", "-B", "clean", "test"]
