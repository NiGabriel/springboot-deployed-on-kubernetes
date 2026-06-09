# Stage 1: Runtime environment
FROM eclipse-temurin:25-jre-alpine

# Create application directory
WORKDIR /app

# Copy the built jar file from the target directory
COPY target/*.jar app.jar

RUN sh -c 'touch /app.jar'

# Expose the application port
EXPOSE 8012

# Execute the application
ENTRYPOINT ["sh", "-c", "java -jar /app.jar"]