# Logistics Backend Java

Project backend Java Spring Boot cho hệ thống quản lý trung tâm giao hàng và logistics.

## Tính năng
- Quản lý Region, Warehouse, Customer, DeliveryAddress, Goods, ShipOrder, ShipmentStatus
- REST API cơ bản cho CRUD và tracking đơn hàng
- Hỗ trợ H2 in-memory database để chạy demo nhanh
- Cấu hình MySQL sẵn sàng nếu cần chuyển sang môi trường thực tế

## Chạy ứng dụng
1. Mở terminal vào thư mục `logistic-backend`
2. Chạy `mvn spring-boot:run`
3. Truy cập API tại `http://localhost:8080`
4. Swagger UI (nếu cài) tại `http://localhost:8080/swagger-ui.html`

## Kết nối database
Hiện tại cấu hình chạy bằng H2. Nếu cần dùng MySQL, sửa `src/main/resources/application.yml`.
