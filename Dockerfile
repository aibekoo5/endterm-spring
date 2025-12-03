FROM eclipse-temurin:17-jdk
LABEL maintainer="aibek"
COPY build/libs/preparingEndterm-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-cp", "app.jar", "com.aibek.preparingEndterm.PreparingEndtermApplication"]
