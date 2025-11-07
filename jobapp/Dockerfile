# Use Eclipse Temurin (replacement for OpenJDK official images)
FROM eclipse-temurin:17-jdk-alpine

# Set working directory inside the container
WORKDIR /jobapp

# Copy the built JAR file from the target directory
COPY target/jobapp-0.0.1-SNAPSHOT.jar jobapp.jar

# Add author label (optional but good practice)
LABEL authors="Vinay"

# Expose the port your Spring Boot app runs on
EXPOSE 8085

# Run the application
ENTRYPOINT ["java", "-jar", "/jobapp/jobapp.jar"]
