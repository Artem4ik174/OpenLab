FROM eclipse-temurin:25-jdk-alpine AS dev

COPY ./docker/backend/entrypoint.sh /entrypoint.sh
RUN chmod +x /entrypoint.sh

EXPOSE 8080
EXPOSE 5005

WORKDIR /app

ENTRYPOINT ["/entrypoint.sh"]
