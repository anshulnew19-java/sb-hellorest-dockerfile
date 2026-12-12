# Use a base image JDK 21
FROM eclipse-temurin:21-jre-alpine

#Maintainer of the File
MAINTAINER Anshul<anshul524@gmail.com>

# Copy the Spring Boot Jar File into the container
COPY target/sb-hellorest-0.0.1-SNAPSHOT.jar /usr/app/

# Set the Working directory inside the Container
WORKDIR /usr/app/

# Expose the port
EXPOSE 8080

# Run the Spring Boot Application
ENTRYPOINT ["java", "-jar", "sb-hellorest-0.0.1-SNAPSHOT.jar"]