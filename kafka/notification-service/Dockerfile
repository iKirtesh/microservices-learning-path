# Use official Gradle image
FROM gradle:8.5-jdk17 AS build

# Set working directory
WORKDIR /app

# Copy only the necessary files
COPY build.gradle .
COPY src ./src

# Generate Gradle wrapper
RUN gradle wrapper --gradle-version 8.5

# Build the application
RUN ./gradlew clean build -x test

# Use a smaller runtime image
FROM eclipse-temurin:17-jre-jammy

# Set working directory
WORKDIR /app

# Copy the built JAR file from the build stage
COPY --from=build /app/build/libs/*.jar app.jar

# Expose the application port
EXPOSE 8083

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
