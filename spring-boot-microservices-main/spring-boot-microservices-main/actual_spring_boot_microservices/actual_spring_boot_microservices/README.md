# Actual Spring Boot Microservices – E-Commerce Demo

This example contains **three independently runnable Spring Boot applications**:

| Service | Port | Responsibility |
|---|---:|---|
| user-service | 8081 | Returns customer information |
| product-service | 8082 | Returns product information |
| order-service | 8083 | Calls User and Product services over HTTP using Spring `RestClient` |

Each service has its own Maven project, application class, configuration and REST API.
The Order Service does not call the other services' Java classes. It makes HTTP requests.

## Requirements
- JDK 17 or later
- Maven 3.8+
- Internet access on first build so Maven can download dependencies

## Run the three services

Open **three separate terminals**, from the extracted project directory.

Terminal 1:
```bash
cd user-service
mvn spring-boot:run
```

Terminal 2:
```bash
cd product-service
mvn spring-boot:run
```

Terminal 3:
```bash
cd order-service
mvn spring-boot:run
```

Wait until all three applications report that they have started.

## Test the APIs

### 1. Get a user
```bash
curl http://localhost:8081/users/1
```
Expected:
```json
{"id":1,"name":"Rahul","email":"rahul@example.com"}
```

### 2. Get a product
```bash
curl http://localhost:8082/products/101
```
Expected:
```json
{"id":101,"name":"Laptop","price":50000.0}
```

### 3. Place an order (Order Service calls User and Product services)
```bash
curl -X POST "http://localhost:8083/orders?userId=1&productId=101&quantity=2"
```
Expected:
```json
{
  "orderId": 1001,
  "userId": 1,
  "customerName": "Rahul",
  "productId": 101,
  "productName": "Laptop",
  "quantity": 2,
  "totalAmount": 100000.0
}
```

On Windows PowerShell, `curl` may be an alias. Use:
```powershell
Invoke-RestMethod -Method Post -Uri "http://localhost:8083/orders?userId=1&productId=101&quantity=2"
```

## Test error handling
Try a missing user:
```bash
curl -i -X POST "http://localhost:8083/orders?userId=99&productId=101&quantity=1"
```
The Order Service returns HTTP 502 with a message indicating that a dependent service returned an error.

## How communication works
1. Client sends `POST /orders` to port 8083.
2. Order Service uses `RestClient` to call `GET http://localhost:8081/users/{id}`.
3. Order Service uses `RestClient` to call `GET http://localhost:8082/products/{id}`.
4. Order Service calculates `price × quantity` and returns the order.

## Important teaching point
These are genuine separate Spring Boot processes, not three controller groups in one application.
For a production system, add persistent databases, authentication, service discovery or centralized configuration as needed, timeouts, retries, circuit breakers, logging and distributed tracing. This classroom example uses in-memory sample data and fixed localhost URLs for clarity.
