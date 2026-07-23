FROM eclipse-temurin:21-jre-alpine

LABEL maintainer="itsupport@gmail.com"

ADD target/project-heatmap-ui-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8092

ENTRYPOINT ["java", "-jar", "app.jar"]