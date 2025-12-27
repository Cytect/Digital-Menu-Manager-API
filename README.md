# Digital Menu Manager API

REST API untuk sistem manajemen menu restoran.

## Teknologi
- Java 17
- Spring Boot 3.5.9
- MySQL
- Maven
- Swagger/OpenAPI

## Cara Menjalankan

### 1. Setup Database
```sql
CREATE DATABASE food_menu_db;
```

### 2. Jalankan Aplikasi
```bash
mvn spring-boot:run
```

### 3. Akses Swagger
```
http://localhost:8080/swagger-ui.html
```

## API Endpoints

### Menu
- `GET /api/menu` - Ambil semua menu
- `GET /api/menu/{id}` - Ambil menu by ID
- `POST /api/menu` - Tambah menu
- `POST /api/menu/batch` - Tambah banyak menu
- `PUT /api/menu/{id}` - Update menu
- `DELETE /api/menu/{id}` - Hapus menu

### Orders
- `GET /api/orders` - Ambil semua pesanan
- `GET /api/orders/{id}` - Ambil pesanan by ID
- `POST /api/orders` - Buat pesanan
- `PATCH /api/orders/{id}/status` - Update status
- `DELETE /api/orders/{id}` - Hapus pesanan

### Tables
- `GET /api/tables` - Ambil semua meja
- `POST /api/tables` - Tambah meja
- `PUT /api/tables/{id}` - Update meja
- `DELETE /api/tables/{id}` - Hapus meja

### Payments
- `GET /api/payments` - Ambil semua pembayaran
- `POST /api/payments` - Buat pembayaran
- `PUT /api/payments/{id}` - Update pembayaran
- `DELETE /api/payments/{id}` - Hapus pembayaran

## Struktur Project

```
src/main/java/com/aydin/productapi/
├── controller/
├── service/
├── repository/
└── model/
```

## Author
Reynard Radithya Aydin - 3FSD1
