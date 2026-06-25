# ================= BUILD =================
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY backend/pom.xml .
COPY docker/maven-settings.xml .

RUN mvn dependency:go-offline \
    -s maven-settings.xml \
    -U \
    --no-transfer-progress

COPY backend/src ./src

RUN mvn clean package \
    -s maven-settings.xml \
    -DskipTests \
    --no-transfer-progress

# ================= RUNTIME =================
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

RUN apt-get update && apt-get install -y --no-install-recommends \
    libc6 \
    libstdc++6 \
    libgcc-s1 \
    libatomic1 \
    zlib1g \
    openssl \
    libssl3 \
    ca-certificates \
    tzdata \
    libclang1 \
    && rm -rf /var/lib/apt/lists/*

RUN mkdir -p /tmp/tdlight

COPY --from=build /app/target/*.jar app.jar

ENV JAVA_TOOL_OPTIONS="-Djava.io.tmpdir=/tmp/tdlight"

EXPOSE 8080

ENTRYPOINT ["java", \
"-Djava.io.tmpdir=/tmp/tdlight", \
"-Dtdlight.native.workdir=/tmp/tdlight", \
"-jar", \
"/app/app.jar"]