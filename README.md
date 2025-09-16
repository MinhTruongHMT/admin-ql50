# 🚀 Project QL50

Ứng dụng Spring Boot / Spring MVC quản lý **QL50**, đóng gói và triển khai dễ dàng bằng **Docker**.

---

## 📦 Yêu cầu môi trường

- [Java 17+](https://adoptium.net/)
- [Maven 3.8+](https://maven.apache.org/)
- [Docker](https://www.docker.com/)
- [Docker Compose](https://docs.docker.com/compose/)

---

## ⚙️ Build ứng dụng

```bash
# Dọn dẹp & build
mvn clean package -DskipTests
```
## 🐳 Docker
### Viết Dockerfile
```bash
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/ql50-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
```
### Build image
```bash
docker build -t myapp:1.0 .
```
### Run container
```bash
docker run -d -p 8080:8080 myapp:1.0
```
