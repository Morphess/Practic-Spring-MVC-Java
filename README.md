# Spring MVC Java

A simple Spring Boot REST API for working with orders without connecting a database. All data is stored in application memory using `OrderRepository`.

## Implemented features

* `Product` class with fields: `id`, `name`, `cost`;
* `Order` class with fields: `id`, `creationDate`, `totalCost`, `products`;
* `OrderRepository` for storing orders in memory;
* getting an order by `id`;
* getting all orders;
* adding a new order;
* `PingController` with the `GET /ping` endpoint;
* `OrderController` with the `/orders` endpoint.

## Run

```bash
mvn spring-boot:run
```

After starting the application, it will be available at:

```text
http://localhost:8080
```

## API test
### 1. Check application is running

```bash
curl http://localhost:8080/ping
```

### 2. Get all orders

```bash
curl http://localhost:8080/orders
```

### 3. Get an order by id

```bash
curl http://localhost:8080/orders/1
```

### 4. Add new order

```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{
    "products": [
      {
        "id": 1,
        "name": "Keyboard",
        "cost": 1200.00
      },
      {
        "id": 2,
        "name": "Mouse",
        "cost": 650.00
      }
    ]
  }'
```

## Author
Morphes

