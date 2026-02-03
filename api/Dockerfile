FROM maven:3.9-amazoncorretto-17 AS maven
WORKDIR /usr/src/app
COPY . /usr/src/app
CMD ["mvn", "-v"]
RUN mvn clean package

FROM eclipse-temurin:17-jdk
WORKDIR /opt/app
COPY --from=maven /usr/src/app/target/grocery-express-0.0.1-SNAPSHOT.jar /opt/app/
ENTRYPOINT ["java","-jar","grocery-express-0.0.1-SNAPSHOT.jar"]