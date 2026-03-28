# Build
FROM maven:3.9.9-eclipse-temurin-21-alpine AS builder
WORKDIR /workstation-update-manager
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

#Runtime
FROM eclipse-temurin:21-jre-alpine
WORKDIR /workstation-update-manager
RUN apk add --no-cache libc6-compat
COPY --from=builder /workstation-update-manager/target/workstation-update-manager-0.0.1.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
