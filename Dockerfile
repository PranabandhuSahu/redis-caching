FROM eclipse-temurin:17-jdk-alpine
VOLUME /tmp
COPY target/*.jar caching.jar
ENTRYPOINT ["java","-jar","/caching.jar"]


