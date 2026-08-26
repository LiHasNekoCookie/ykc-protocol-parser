FROM eclipse-temurin:8-jre

WORKDIR /app

COPY ykc-main.jar /app/app.jar

EXPOSE 38721

ENTRYPOINT ["java", "-jar", "/app/app.jar"]