# 1. OpenJDK 21 베이스 이미지 사용
FROM eclipse-temurin:21-jdk AS build

WORKDIR /app
COPY todoapp-0.0.1-SNAPSHOT.jar app.jar

# 2. 애플리케이션 실행 명령어
RUN chmod +x gradlew
RUN ./gradlew clean bootJar --no-daemon

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/build/libs/expense-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 10000

ENTRYPOINT ["java", "-jar", "app.jar"]