FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY target/orderservice-0.0.1-SNAPSHOT.jar orderservice.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "orderservice.jar"]
