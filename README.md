# Inventory Billing System - Backend

Spring Boot REST API for Inventory Management with Billing System.

## Features
- Product Management (CRUD)
- Inventory Tracking
- Order Management
- Invoice Generation & Payment Tracking
- Low Stock Alerts
- Tax Calculation (18% GST)

## Prerequisites
- Java 17+
- Maven 3.6+
- PostgreSQL 12+

## Installation

1. Clone the repository
2. Set environment variables:
   ```bash
   export DB_HOST=localhost
   export DB_PORT=5432
   export DB_NAME=inventory_db
   export DB_USER=postgres
   export DB_PASSWORD=your_password
   ```

3. Build the project:
   ```bash
   mvn clean install
   ```

4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

## API Endpoints

### Products
- `GET /api/products` - List all products
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/low-stock` - Get low stock products
- `POST /api/products` - Create product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

### Orders
- `GET /api/orders` - List all orders
- `GET /api/orders/{id}` - Get order by ID
- `POST /api/orders` - Create order
- `PUT /api/orders/{id}/status` - Update order status

### Invoices
- `GET /api/invoices` - List all invoices
- `GET /api/invoices/{id}` - Get invoice by ID
- `GET /api/invoices/pending` - Get pending invoices
- `POST /api/invoices/generate` - Generate invoice for order
- `POST /api/invoices/{id}/payment` - Record payment

## Database Schema

### Tables
- `products` - Product catalog
- `orders` - Customer orders
- `order_items` - Order line items
- `invoices` - Generated invoices

## Deployment

See deployment guide in the main repository README.
