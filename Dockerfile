# Stage 1: build with Maven (uses Java 17)
FROM maven:3.9-eclipse-temurin-17 as builder
WORKDIR /workspace

# 复制 maven wrapper 及 pom，先下载依赖以利用缓存
COPY pom.xml mvnw ./
COPY .mvn .mvn
RUN ./mvnw -B -ntp -DskipTests dependency:go-offline

# 复制源码并构建
COPY src ./src
RUN ./mvnw -B -ntp -DskipTests package -DskipITs

# Stage 2: runtime image (smaller)
FROM eclipse-temurin:17-jre-focal
WORKDIR /app

# 设置非 root 用户（可选，确保文件权限）
RUN useradd -m appuser || true
USER appuser

# Copy jar built in previous stage (匹配 target/*.jar)
COPY --from=builder --chown=appuser:appuser /workspace/target/*.jar app.jar

# JVM tuning（可通过环境变量覆盖 JAVA_OPTS）
ENV JAVA_OPTS="-Xms256m -Xmx512m -Djava.security.egd=file:/dev/./urandom"

# 默认为 local profile（docker-compose 会覆盖）
ENV SPRING_PROFILES_ACTIVE=local

ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar /app/app.jar"]