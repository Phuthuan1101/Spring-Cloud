# Lịch sử thay đổi (history)

Ngày: 2025-09-08

Tóm tắt các hành động chính đã thực hiện trong workspace (tương ứng cùng cấp với `project-plan.md`):

- Tạo project mới: `spring-cloud-generated` (mô-đun microservices theo project-plan).
  - Modules tạo: `config-server`, `eureka-server`, `gateway-server`, `admin-server`, `auth-server`, `service-product`, `service-user`, `mail-service`, `frontend`, `config-repo`, `infra`.
- Tạo file cấu hình và triển khai:
  - `infra/docker-compose.yml` (Kafka, Zookeeper, Keycloak, Config-repo, Zipkin, Postgres, các service).
  - `config-repo/*-dev.yml` cho các service để mount vào Config Server.
- Triển khai logic cơ bản:
  - `mail-service`: Kafka consumer (`MailEventListener`), `MailEvent` model, `MailSenderService` (JavaMailSender), REST endpoint để test gửi mail.
  - `service-user` và `service-product`: REST controller (in-memory) và Kafka producer để phát `mail-events` khi tạo/xóa.
- Tạo Dockerfile cho các module chính.
- Tạo frontend React đơn giản (`frontend/`).

Chỉnh sửa và tối ưu POM (sửa lỗi định dạng / phụ thuộc):
- Đã sửa các `pom.xml` không hợp lệ / placeholder cho:
  - `app/auth-server/pom.xml` (đã sửa trước đó)
  - `app/admin-server/pom.xml` (sửa và chuyển dependency `spring-boot-admin` sang property)
  - `app/service-user/pom.xml`
  - `app/service-product/pom.xml`
  - `app/gateway-server/pom.xml`
  - `app/config-server/pom.xml`
  - `app/eureka-server/pom.xml`
  - `app/mail-service/pom.xml`
- Parent `pom.xml` cập nhật: thêm property `spring-boot-admin.version` (mặc định `3.2.4`) và thêm `maven-jar-plugin` trong `pluginManagement`.

Xác minh / build:
- Đã thử chạy `mvn -DskipTests clean package` trong môi trường VS Code terminal, nhưng môi trường không có Maven (`mvn` không được nhận diện). Vì vậy build chưa được xác nhận ở đây.

Các vấn đề/ghi chú quan trọng:
- Một số cấu hình (ví dụ: JWKS URL, service hostnames) đã được điều chỉnh để dùng hostnames Docker (ví dụ `keycloak`, `config-server`, `eureka-server`, `kafka`) trong `application.yml` nhưng cần kiểm tra kỹ khi chạy docker-compose.
- Keycloak realm và SMTP credentials chưa được cung cấp; cần để kiểm thử authentication và gửi mail.

Bước tiếp theo đề xuất:
1. Chạy local build: `cd spring-cloud-generated; mvn -DskipTests clean package` (trên máy của bạn, nơi có Maven).
2. Nếu build OK: khởi động docker-compose: `docker compose -f infra/docker-compose.yml up --build`.
3. Cần cung cấp (nếu muốn tôi chuẩn bị): Keycloak realm export (realm.json) và test SMTP credentials để cập nhật `config-repo/mail-service-dev.yml`.

-- Log tóm tắt bởi công cụ tự động tạo project
