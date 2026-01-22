FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY . .
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/discography-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8081
ENV PORT=8081
ENV SPRING_DATASOURCE_URL=jdbc:postgresql://dpg-d5olc1d6ubrc73dmooi0-a.oregon-postgres.render.com:5432/discography_xu0b
ENV SPRING_DATASOURCE_USERNAME=disco
ENV SPRING_DATASOURCE_PASSWORD=qhJ4GNFOip3bogK4tUYKYCXforqbrrt1
CMD ["java", "-jar", "app.jar"]
