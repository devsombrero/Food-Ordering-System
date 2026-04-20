FROM eclipse-temurin:17-jdk

LABEL maintainer="devsombrero"
LABEL app="restaurant-container"
LABEL version="1.0"

WORKDIR /app

ENV JAVA_OPTS="-Xms256m -Xmx512m"
ENV APP_NAME="restaurant-container"
ENV JAR_FILE="restaurant-container-1.0.jar"

COPY target/${JAR_FILE} app.jar

EXPOSE 8183

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]