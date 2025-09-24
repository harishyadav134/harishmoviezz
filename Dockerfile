FROM eclipse-temurin:17-jdk AS build
WORKDIR /app

# Copy Maven wrapper and related files
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Make mvnw executable
RUN chmod +x mvnw

# Download dependencies
RUN ./mvnw dependency:go-offline

# Copy source and build
COPY src ./src
RUN ./mvnw package -DskipTests

# Runtime image
FROM eclipse-temurin:17-jre
WORKDIR /app

COPY --from=build /app/target/m_recommender-0.0.1-SNAPSHOT.jar app.jar

# Render sets PORT environment variable automatically
ENV PORT=10000
EXPOSE ${PORT}

CMD ["sh", "-c", "java -jar app.jar --server.port=${PORT}"]
