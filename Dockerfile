# 1. OpenJDK 21 베이스 이미지 사용
FROM eclipse-temurin:21-jdk

COPY todoapp-0.0.1-SNAPSHOT.jar app.jar

# 2. 애플리케이션 실행 명령어
ENTRYPOINT ["java", "-jar", "app.jar"]

#dd