FROM eclipse-temurin:21-jre-alpine

LABEL maintainer="itsupport@gmail.com"

# 複製 JAR 檔案並改名，方便管理
ADD target/project-data-provider-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8090

ENTRYPOINT ["java", "-jar", "app.jar"]