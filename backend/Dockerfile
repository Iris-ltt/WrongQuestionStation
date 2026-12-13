# 第一阶段：用Maven镜像编译打包
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# 第二阶段：只带运行环境和jar包，体积更小
FROM eclipse-temurin:17-jre
WORKDIR /app
# 【修改】原来没有→新增建data目录，原因：H2文件数据库路径是./data/，容器里默认没这个文件夹，不建会启动失败
RUN mkdir -p /app/data
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
