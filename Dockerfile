# Use a base image with JDK
FROM openjdk:17-jdk-slim

# Set environment variable for Java options (optional)
ENV JAVA_OPTS=""

# Set working directory in container
WORKDIR /app

# Copy the JAR file into the container
COPY target/demo-afsd-0.0.1-SNAPSHOT.jar app.jar

# Expose the port Spring Boot runs on
EXPOSE 8080

# Run the JAR
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
