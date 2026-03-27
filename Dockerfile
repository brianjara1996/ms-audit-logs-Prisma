# Dockerfile
ARG BASE_IMG_REPO_URL=eclipse-temurin
ARG BASE_IMAGE_VERSION=21-jre-alpine

FROM $BASE_IMG_REPO_URL:$BASE_IMAGE_VERSION
LABEL name=ms-security-audit

RUN apk add --no-cache bash && \
    addgroup --system javauser && \
    adduser -S -s /bin/false -G javauser javauser && \
    mkdir -p /opt/ms-security-audit && \
    chown javauser:javauser /opt/ms-security-audit

WORKDIR /opt/ms-security-audit
USER javauser

COPY target/*.jar /opt/ms-security-audit/

CMD ["java", "-XX:MaxRAMPercentage=50.0", "-XX:InitialRAMPercentage=50.0", "-jar", "api.jar"]
