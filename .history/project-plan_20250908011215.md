
# Kiến trúc & Kế hoạch Project Spring Cloud (Tiếng Việt)

Mục tiêu: Xây dựng một project microservices sử dụng các service của Spring Cloud:
- Spring Profiles
- Spring Cloud Config (tập trung cấu hình)
- Service Discovery (Eureka)
- API Gateway (Spring Cloud Gateway)
- Authentication & Authorization (Keycloak)
- Spring Boot Admin (giám sát service)
- Circuit Breaker (Resilience4j hoặc Spring Cloud Circuit Breaker)
- Kafka (pub/sub, event-driven)
- Dockerize tất cả và dùng docker-compose để khởi động môi trường dev

## Thay đổi quan trọng: Sử dụng Keycloak cho Auth (Tiếng Việt)
implement trong auth-serice

## Spring Boot Admin (Admin Server) (Tiếng Việt)
Đã bổ sung module admin-server (Spring Boot Admin) vào kiến trúc. Mục đích:
- Trung tâm hiển thị trạng thái / health / metrics của các service.
- Thu thập thông tin actutator (health, metrics, loggers, env).
- Thường chạy trên port 8081 (mặc định trong ví dụ).
- Cách register:
  - dùng Eureka discovery — admin-server đọc các instance từ Eureka và hiển thị chúng (không cần client registration).
  
- Lưu ý bảo mật: Admin UI nên được bảo vệ (sử dụng auth-service để acceess) khi chạy production.

Kết quả: admin-server đã được thêm vào docker-compose và có skeleton code trong `admin-server/`.
---

## Kiến trúc tổng quan (cập nhật)
- Config Server (Spring Cloud Config) -> quản lý config cho tất cả service bằng Git repo (hoặc filesystem).
- Service Registry (Eureka) -> đăng ký service để gateway, admin-server và các service khác discover.
- Spring Boot Admin -> giám sát service, tích hợp với Eureka.
- API Gateway (Spring Cloud Gateway) -> route, authentication filter, rate limit, circuit breaker.
- Keycloak -> phát access/refresh token (OAuth2/OpenID Connect).
- Microservices (user-service, product-service, order-service, ...):
  - Kết nối Kafka (producer/consumer).
  - Bảo mật Resource Server (JWT token validation).
  - Sử dụng Spring Profiles: dev, prod.


## Module của project
- config-server
- eureka-server
- gateway-server
- auth-server(xác thực thông qua keycloak)
- admin-server (Spring Boot Admin)
- service-product (thêm sửa xóa sảm phẩm)
- service-user (quản lý user loggin hệ thống)
- mail-service (Kafka mail consumer, gửi mail bằng dịch vụ của SMTP) 
- shared-lib
- infra/docker-compose (kafka, zookeeper)

---

## Cách cấu hình & chạy liên quan đến Admin
- Đảm bảo mỗi service expose actuator endpoints (prometheus, health, metrics, env, loggers).
- Config Server / service config (config-repo) đã bật: management.endpoints.web.exposure.include: "*"
- admin-server cấu hình để dùng Eureka để discover services; nên giữ `eureka.client.service-url.defaultZone` trỏ tới eureka-server.
- Nếu bạn muốn services tự đăng ký vào Admin (Option B), thêm dependency `spring-boot-admin-starter-client` vào dịch vụ và cấu hình:
  spring.boot.admin.client.url=http://admin-server:8081

---

## Tech stack & version gợi ý
- Java 21 (LTS)
- Spring Boot 3.x
- Spring Cloud 2023.x (Hoxton/2021/2022 thay đổi theo release train — dùng release tương thích với Boot 3)
- Spring Authorization Server (nếu dùng Spring-based OAuth)
- Spring Security (Resource Server JWT)
- Spring Cloud Gateway
- Spring Cloud Config
- Eureka (Discovery)
- Resilience4j (Circuit Breaker + Rate Limiter)
- Kafka (Spring for Apache Kafka)
- Docker, docker-compose
- postgress 16
- Maven

---

## Cấu trúc repository (gợi ý)
- config-repo/ (repo chứa config .yml cho từng service)
- app/
  ├── config-server/
  │   └── Dockerfile
  ├── eureka-server/
  │   └── Dockerfile
  ├── gateway-server/
  │   └── Dockerfile
  ├── auth-server/
  │   └── Dockerfile
  ├── admin-server/
  │   └── Dockerfile
  ├── service-user/
  │   └── Dockerfile
  ├── service-product/
  │   └── Dockerfile
  ├── mail-service/
  │   ├── Dockerfile
  └── shared-lib/
- infra/
  └── docker-compose.yml

---
### Tích hợp gửi mail qua Kafka 

- Khi có sự kiện cần gửi mail ( đăng ký user, thêm sản phầm thành công), service sẽ gửi message thông qua STMP


## Tài liệu tham khảo hữu ích
- Spring Cloud Official Docs
- Spring Authorization Server docs
- Spring for Apache Kafka docs
- Resilience4j docs
- Docker Hub images docs (bitnami kafka/zookeeper)


## Task No.1. Step gen source
### 1.1. Tạo project maven spring boot
### 1.2. Tạo module config-server
### 1.3. Tạo module eureka-server
### 1.4. Tạo module gateway-server
### 1.5. Tạo module admin-server
### 1.6. Tạo module service-user
### 1.7. Tạo module service-product
### 1.8. Tạo module mail-service

-----
## Task No.2. implement logic của từng module (hãy hoàn thành code từ các mô tả 2.1 - 2.7 bên dưới)
### 2.1. Module config-server nơi chưa các config chung của service khác như DB config, kafka , keycloak,..
### 2.2. eureka-server nhiệm vụ giống eureka của spring cloud quản lý cho toàn bộ các service khác
### 2.3. gateway-server là spring cloud gateway cho toàn bộ service
### 2.4. admin-server là spring cloud admin cho toàn bộ service
### 2.5. service-user: đăng ký user, xóa user và gửi mail thông qua mail-service khi đăng ký user thành công
### 2.6. service-product: Tạo sản phẩm mới, xóa sản phẩm và gửi mail thông qua mail-service khi Tạo mới sản phẩm thành công
### 2.7. module mail-service : gửi mail đến email chỉ định và người gửi chỉ đinh ví dự from : thuan@gamil.com, to : viet@gamil.com

---
### Task No.3. Task Tạo một project FE bằng reactjs có layout đơn giản để sử dụng các service trên 


