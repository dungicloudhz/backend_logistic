# API Documentation - Logistics Backend

## Base URL

`http://localhost:8080/api`

---

## 1. Region API

### 1.1 Get all regions

- Method: `GET`
- URL: `/api/regions`
- Response: `200 OK`
- Response body: array of Region objects

Example response:
```json
[
  {
    "regionId": 1,
    "regionCode": "MB-HN",
    "regionName": "Hà Nội",
    "zoneArea": "Miền Bắc",
    "isActive": true
  }
]
```

### 1.2 Get region by ID

- Method: `GET`
- URL: `/api/regions/{regionId}`
- Path parameter:
  - `regionId` (Integer)
- Response: `200 OK` or `404 Not Found`

Example response:
```json
{
  "regionId": 1,
  "regionCode": "MB-HN",
  "regionName": "Hà Nội",
  "zoneArea": "Miền Bắc",
  "isActive": true
}
```

### 1.3 Create region

- Method: `POST`
- URL: `/api/regions`
- Request body:
```json
{
  "regionId": 4,
  "regionCode": "MN-CT",
  "regionName": "Cần Thơ",
  "zoneArea": "Miền Nam",
  "isActive": true
}
```
- Response: `200 OK`
- Response body: created Region object

---

## 2. Warehouse API

### 2.1 Get all warehouses

- Method: `GET`
- URL: `/api/warehouses`
- Response: `200 OK`
- Response body: array of Warehouse objects

Example response:
```json
[
  {
    "warehouseId": "WH-001",
    "warehouseName": "Kho Hà Nội - Trung tâm",
    "region": {
      "regionId": 1,
      "regionCode": "MB-HN",
      "regionName": "Hà Nội",
      "zoneArea": "Miền Bắc",
      "isActive": true
    },
    "address": "123 Đường Giải Phóng, Hai Bà Trưng",
    "province": "Hà Nội",
    "capacity": 5000,
    "currentLoad": 3200,
    "managerName": "Nguyễn Văn Minh",
    "phone": "024.1234.5678",
    "isActive": true
  }
]
```

### 2.2 Get warehouse by ID

- Method: `GET`
- URL: `/api/warehouses/{warehouseId}`
- Path parameter:
  - `warehouseId` (String)
- Response: `200 OK` or `404 Not Found`

### 2.3 Create warehouse

- Method: `POST`
- URL: `/api/warehouses`
- Request body:
```json
{
  "warehouseId": "WH-010",
  "warehouseName": "Kho mới",
  "region": { "regionId": 1 },
  "address": "Số 1 Phố X",
  "province": "Hà Nội",
  "capacity": 3000,
  "currentLoad": 0,
  "managerName": "Nguyễn Văn A",
  "phone": "0901234567",
  "isActive": true
}
```
- Response: `200 OK`

---

## 3. Customer API

### 3.1 Get all customers

- Method: `GET`
- URL: `/api/customers`
- Response: `200 OK`
- Response body: array of Customer objects

Example response:
```json
[
  {
    "customerId": "KH-2024000001",
    "fullName": "Nguyễn Thị Hoa",
    "customerType": "Individual",
    "phone": "0901234567",
    "email": "hoa@gmail.com",
    "taxCode": null,
    "region": {
      "regionId": 1,
      "regionCode": "MB-HN",
      "regionName": "Hà Nội",
      "zoneArea": "Miền Bắc",
      "isActive": true
    },
    "defaultAddress": "12 Phố Huế, Hai Bà Trưng, Hà Nội",
    "totalOrders": 15,
    "loyaltyPoint": 500,
    "isActive": true
  }
]
```

### 3.2 Get customer by ID

- Method: `GET`
- URL: `/api/customers/{customerId}`
- Path parameter:
  - `customerId` (String)
- Response: `200 OK` or `404 Not Found`

### 3.3 Create customer

- Method: `POST`
- URL: `/api/customers`
- Request body:
```json
{
  "customerId": "KH-2024000010",
  "fullName": "Công ty XYZ",
  "customerType": "Business",
  "phone": "0912345678",
  "email": "contact@xyz.vn",
  "taxCode": "0101234567",
  "region": { "regionId": 1 },
  "defaultAddress": "88 Bạch Mai, Hà Nội",
  "totalOrders": 0,
  "loyaltyPoint": 0,
  "isActive": true
}
```
- Response: `200 OK`

---

## 4. Order API

### 4.1 Get all orders

- Method: `GET`
- URL: `/api/orders`
- Response: `200 OK`
- Response body: array of ShipOrder objects

### 4.2 Get order by ID

- Method: `GET`
- URL: `/api/orders/{orderId}`
- Path parameter:
  - `orderId` (String)
- Response: `200 OK` or `404 Not Found`

### 4.3 Create order

- Method: `POST`
- URL: `/api/orders`
- Request body:
```json
{
  "orderId": "DH-20250410-00001",
  "senderId": "KH-2024000001",
  "receiverId": "KH-2024000003",
  "senderAddressId": "ADDR-00000001",
  "receiverAddressId": "ADDR-00000003",
  "goodsId": "HH-000001",
  "quantity": 1,
  "totalWeight": 12.50,
  "totalVolume": 0.05,
  "serviceType": "Standard",
  "paymentType": "Prepaid",
  "codAmount": null,
  "shippingFee": 50000.0,
  "insuranceFee": 10000.0,
  "originWarehouseId": "WH-001",
  "destWarehouseId": "WH-002",
  "regionId": 1,
  "assignedStaffId": "NV-000001",
  "assignedVehicleId": "VH-000001",
  "note": "Giao tiết kiệm",
  "estimatedDelivery": "2025-04-15"
}
```
- Required fields:
  - `orderId`, `senderId`, `receiverId`, `senderAddressId`, `receiverAddressId`, `goodsId`
  - `quantity`, `totalWeight`, `serviceType`, `paymentType`, `shippingFee`
  - `originWarehouseId`, `destWarehouseId`, `regionId`
- Response: `200 OK` with created ShipOrder object

### 4.4 Update order status

- Method: `PUT`
- URL: `/api/orders/{orderId}/status`
- Path parameter:
  - `orderId` (String)
- Request body:
```json
{
  "newStatus": "InTransit",
  "location": "Kho Hà Nội",
  "warehouseId": "WH-001",
  "staffId": "NV-000001",
  "note": "Xe đang khởi hành",
  "latitude": 21.0308,
  "longitude": 105.8468
}
```
- Required field: `newStatus`
- Response: `200 OK` with updated ShipOrder object

### 4.5 Track order

- Method: `GET`
- URL: `/api/orders/{orderId}/tracking`
- Path parameter:
  - `orderId` (String)
- Response: `200 OK`
- Response body: array of ShipmentStatus objects

Example response:
```json
[
  {
    "statusId": 1,
    "orderId": "DH-20250410-00001",
    "statusCode": "Created",
    "statusName": "Đơn hàng được tạo",
    "location": null,
    "warehouseId": "WH-001",
    "staffId": null,
    "note": "Đơn hàng tạo mới",
    "latitude": null,
    "longitude": null,
    "createdAt": "2025-04-10T08:00:00"
  },
  {
    "statusId": 2,
    "orderId": "DH-20250410-00001",
    "statusCode": "InTransit",
    "statusName": "InTransit",
    "location": "Kho Hà Nội",
    "warehouseId": "WH-001",
    "staffId": "NV-000001",
    "note": "Xe đang khởi hành",
    "latitude": 21.0308,
    "longitude": 105.8468,
    "createdAt": "2025-04-10T10:30:00"
  }
]
```

---

## 5. Notes

- Tất cả endpoint trả về `200 OK` khi thành công.
- Nếu tài nguyên không tồn tại, hệ thống trả `404 Not Found`.
- Các lỗi validation trả `400 Bad Request` với danh sách trường lỗi.
- Mô hình dữ liệu hiện tại dùng `Region`, `Warehouse`, `Customer`, `ShipOrder`, `ShipmentStatus`.

---

## 6. Chạy thử

1. Chạy ứng dụng: `mvn spring-boot:run`
2. Truy cập: `http://localhost:8080`
3. Gọi API bằng công cụ như Postman hoặc curl.
