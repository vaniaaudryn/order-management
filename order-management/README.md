# Order Management System

A Spring Boot-based Order Management System with integrated validation, business rules, and a relational database setup.

## 🚀 Tech Stack
- **Framework**: Spring Boot 3+
- **Database**: MySQL / MariaDB
- **ORM**: Spring Data JPA (Hibernate)
- **Validation**: Jakarta Validation (Hibernate Validator)
- **API Style**: RESTful

## 📊 Database Schema
The project uses the following entities:
- **Category**: Product grouping (Electronics, Furniture, etc.)
- **Product**: Goods with SKU, price, and stock.
- **Customer**: User details with unique email.
- **Order**: Main order entity tracking total amount and status.
- **OrderItem**: Detailed list of products in each order.

## 🛠️ Core Features & Business Rules

### 1. Product Management
- **SKU Validation**: Every product must have a unique SKU.
- **Name Length**: Product names must be at least 3 characters long.
- **Category Mapping**: Products are grouped into specific categories.

### 2. Customer Management
- **Unique Email**: Customers cannot register with an email that is already in use.

### 3. Order Management Flow
- **Stock Control**: When an order is created, the system checks product stock and reduces it automatically.
- **Status Rules**:
    - Default status is `PENDING`.
    - **Transition Rule**: An order **cannot** move directly from `PENDING` to `SHIPPED`. It must go through an intermediate status (e.g., `PROCESSING`).
- **Order Cancellation**:
    - Orders can be cancelled if they haven't been `SHIPPED`.
    - **Stock Restoration**: Cancelling an order automatically returns the product stock to the inventory.

## 📍 API Endpoints

### Products
- `GET /api/products`: List all products.
- `GET /api/products/search?name=...`: Search products by name.
- `GET /api/products/sku/{sku}`: Find product by unique SKU.
- `POST /api/products`: Create new product.

### Categories
- `GET /api/categories`: List all categories.
- `GET /api/categories/{id}/products`: Get all products within a category.

### Customers
- `GET /api/customers`: List all customers.
- `POST /api/customers`: Register new customer (Validates unique email).
- `PUT /api/customers/{id}`: Update customer details.

### Orders
- `GET /api/orders`: List all orders.
- `GET /api/orders/{id}`: Get order details with items.
- `POST /api/orders?customerId=...`: Create new order.
- `POST /api/orders/{id}/cancel`: Cancel an order and restore stock.
- `PUT /api/orders/{id}/status?status=...`: Update order status (Includes validation rules).

## 🧪 Error Handling
The system uses a `GlobalExceptionHandler` to provide standardized error responses:
```json
{
  "timestamp": "2026-04-19T19:20:07",
  "status": 400,
  "errors": {
    "name": "Nama produk minimal 3 karakter"
  }
}
```

## 📝 How to Run
1. Configure your database in `src/main/resources/application.properties`.
2. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Data will be automatically initialized by `DataInitializer` on the first run.

## 📦 Postman Collection
Import the `Order_Management_API.postman_collection.json` file located in the root directory to test all positive and negative scenarios.
