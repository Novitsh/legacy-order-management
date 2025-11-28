# Legacy Order Management System

A Spring Boot 2.x application implementing an e-commerce order management system with a layered architecture (MVC pattern with Service and Repository layers).

## Technology Stack

- **Java**: 11+
- **Framework**: Spring Boot 2.7.0
- **ORM**: Spring Data JPA with Hibernate
- **Database**: H2 (in-memory, for testing)
- **Build Tool**: Maven

## Project Structure

```
legacy-order-management/
├── src/main/java/com/ecommerce/
│   ├── EcommerceApplication.java       # Spring Boot entry point
│   ├── InitDataLoader.java             # Sample data initialization
│   ├── models/
│   │   ├── Order.java                  # Order entity
│   │   ├── Customer.java               # Customer entity
│   │   └── OrderItem.java              # OrderItem entity
│   ├── repositories/
│   │   ├── OrderRepository.java        # Order data access
│   │   ├── CustomerRepository.java     # Customer data access
│   │   └── OrderItemRepository.java    # OrderItem data access
│   ├── services/
│   │   ├── OrderService.java           # Order business logic
│   │   └── CustomerService.java        # Customer business logic
│   └── controllers/
│       ├── OrderController.java        # Order REST endpoints
│       └── CustomerController.java     # Customer REST endpoints
├── src/test/java/
│   └── com/ecommerce/services/
│       └── OrderServiceTest.java       # Unit tests
├── src/main/resources/
│   └── application.properties          # Spring Boot configuration
├── pom.xml                             # Maven dependencies
├── .gitignore                          # Git ignore rules
└── README.md                           # This file
```

## Features

### Customer Management
- Register new customers with email, phone, and address
- Retrieve customer information by ID or email
- Update customer details

### Order Management
- Create orders with multiple items
- Track order status (PENDING, PROCESSING, COMPLETED, CANCELLED)
- Retrieve orders by ID or customer ID
- Update order status
- Cancel orders

### Order Items
- Add multiple items to an order
- Track quantity and unit price per item
- Automatic total calculation based on items

## API Endpoints

### Customer Endpoints
- `POST /api/customers` - Register a new customer
- `GET /api/customers/{id}` - Get customer by ID
- `PUT /api/customers/{id}` - Update customer information
- `GET /api/customers/email/{email}` - Find customer by email

### Order Endpoints
- `POST /api/orders` - Create a new order
- `GET /api/orders/{id}` - Get order by ID
- `PUT /api/orders/{id}/status` - Update order status
- `DELETE /api/orders/{id}` - Cancel an order
- `GET /api/orders/customer/{customerId}` - Get all orders for a customer

## Getting Started

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd legacy-order-management
```

2. Build the project:
```bash
mvn clean install
```

### Running the Application

Start the application with:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### H2 Console

Access the H2 database console at:
```
http://localhost:8080/h2-console
```

Connection details:
- **JDBC URL**: `jdbc:h2:mem:ordersdb`
- **Username**: `sa`
- **Password**: (leave empty)

## Sample Data

On application startup, sample data is automatically loaded:
- 2 customers with sample information
- 2 orders with multiple items per order

## Running Tests

Execute unit tests with:
```bash
mvn test
```

## Example Requests

### Register a Customer
```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Johnson",
    "email": "alice.johnson@example.com",
    "phone": "+1-555-0102",
    "address": "789 Pine St, Springfield, IL 62703"
  }'
```

### Create an Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "items": [
      {
        "productId": 1001,
        "quantity": 2,
        "unitPrice": 29.99
      },
      {
        "productId": 1002,
        "quantity": 1,
        "unitPrice": 49.99
      }
    ]
  }'
```

### Update Order Status
```bash
curl -X PUT http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "PROCESSING"}'
```

## Database Schema

### Customers Table
- `id` (Long) - Primary key, auto-generated
- `name` (String) - Customer full name
- `email` (String) - Unique email address
- `phone` (String) - Phone number
- `address` (String) - Physical address
- `created_at` (LocalDateTime) - Record creation timestamp
- `updated_at` (LocalDateTime) - Last update timestamp

### Orders Table
- `id` (Long) - Primary key, auto-generated
- `order_number` (String) - Unique order identifier
- `customer_id` (Long) - Foreign key to customers
- `total_amount` (BigDecimal) - Total order amount
- `status` (String) - Order status
- `created_at` (LocalDateTime) - Order creation timestamp
- `updated_at` (LocalDateTime) - Last update timestamp

### Order Items Table
- `id` (Long) - Primary key, auto-generated
- `order_id` (Long) - Foreign key to orders
- `product_id` (Long) - Product identifier
- `quantity` (Integer) - Quantity ordered
- `unit_price` (BigDecimal) - Price per unit

## Error Handling

The API returns appropriate HTTP status codes:
- `200 OK` - Successful operation
- `201 CREATED` - Resource successfully created
- `400 BAD REQUEST` - Invalid input
- `404 NOT FOUND` - Resource not found
- `409 CONFLICT` - Business logic conflict (e.g., duplicate email)

## Notes

- Timestamps are automatically managed by JPA lifecycle callbacks
- Email addresses are unique constraints at the database level
- Order status transitions are not strictly enforced (allows flexibility)
- All monetary values use BigDecimal for precision

## License

This project is for testing purposes only.
