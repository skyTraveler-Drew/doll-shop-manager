# Dockerfile - 使用 Maven Wrapper（./mvnw）保证与项目中 .mvn/wrapper 指定的 Maven 版本一致
# 说明：
# - 采用 multi-stage build：builder 使用 JDK 17 并运行项目内的 mvnw（不依赖宿主的全局 mvn）
# - 利用 BuildKit 的 cache mount 提速依赖下载（构建时请启用 DOCKER_BUILDKIT=1）
# - 运行阶段使用轻量 JRE 镜像并以非 root 用户运行
#
# 构建示例（启用 BuildKit 以使用 --mount cache）:
#   DOCKER_BUILDKIT=1 docker build -t doll-shop-manager:local .
# 运行示例:
#   docker run --rm -e MYSQL_HOST=host.docker.internal -e MYSQL_PASSWORD=secret -e SPRING_PROFILES_ACTIVE=local -p 8080:8080 -p 9090:9090 doll-shop-manager:local

########################################
# 1) Builder stage - use project mvnw
########################################
FROM eclipse-temurin:17-jdk AS builder

WORKDIR /workspace

# 复制 wrapper 脚本与配置（保证使用项目指定的 Maven 版本）
COPY mvnw mvnw
COPY .mvn .mvn
# 复制 pom 以便利用 docker 层缓存加速依赖下载
COPY pom.xml .

# 使 mvnw 可执行
RUN chmod +x mvnw

# 使用 BuildKit 的 cache 加速依赖下载并离线准备（可选，需启用 DOCKER_BUILDKIT=1）
# 首先下载依赖（dependency:go-offline），然后执行打包（skip tests 默认以加快镜像构建）
RUN --mount=type=cache,target=/root/.m2 \
    ./mvnw -B -Dmaven.repo.local=/root/.m2 dependency:go-offline

# 复制源码并构建
COPY src ./src

RUN --mount=type=cache,target=/root/.m2 \
    ./mvnw -B -Dmaven.repo.local=/root/.m2 -DskipTests package

# 输出构建产物检查（可选）
RUN ls -lah target || true

########################################
# 2) Runtime stage
########################################
FROM eclipse-temurin:17-jre AS runtime

ENV APP_HOME=/app
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
WORKDIR ${APP_HOME}

# 复制 jar（通配符允许 Spring Boot 可执行 jar 任意命名）
COPY --from=builder /workspace/target/*.jar app.jar

# 可选安装 curl 用于健康检查
RUN apk add --no-cache curl

EXPOSE 8080
EXPOSE 9090

LABEL org.opencontainers.image.source="https://github.com/skyTraveler-Drew/doll-shop-manager"
LABEL org.opencontainers.image.authors="LiXiaoRong@3516741137@qq.com"

ENV JAVA_OPTS="-Xms256m -Xmx512m -XX:+UseG1GC"
ENV HEALTH_ENDPOINT="http://localhost:9090/actuator/health"

HEALTHCHECK --interval=30s --timeout=5s --start-period=10s --retries=3 \
  CMD curl -f $HEALTH_ENDPOINT || exit 1

USER appuser

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar ${JAVA_OPTS_MORE:-}"]