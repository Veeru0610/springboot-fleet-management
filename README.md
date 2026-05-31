# Logistics Management System

A Spring Boot REST API application for managing logistics operations, including customers, orders, drivers, trucks, carriers, and delivery addresses.

## 📌 Project Overview

This project automates logistics and shipment management processes. It allows customers to place orders and enables administrators to manage drivers, trucks, carriers, addresses, and order tracking.

## 🚀 Features

### Customer Module
- Register Customer
- Find Customer Details
- Delete Customer
- Place Orders
- View Customer Orders

### Admin Module
- Manage Drivers
- Manage Trucks
- Manage Carriers
- Manage Addresses
- View All Orders
- Assign Truck and Carrier to Driver
- Update Order Status (Loading)
- Update Order Status (Unloading)

### Order Management
- Create Orders
- Track Order Status
- Assign Delivery Resources
- Manage Shipment Lifecycle

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API
- Postman

---

## 📂 Project Structure

```
src/main/java
│
├── controller
├── service
├── repository
├── entity
├── dto
├── exception
└── configuration
```

---

## 🔗 API Endpoints

### Customer APIs

| Method | Endpoint | Description |
|----------|----------|-------------|
| POST | /customer/save | Save Customer |
| GET | /customer/find | Find Customer |
| DELETE | /customer/delete | Delete Customer |
| POST | /customer/placeorder | Place Order |
| GET | /customer/getallorders | Get Customer Orders |

### Admin APIs

#### Driver

| Method | Endpoint |
|----------|----------|
| POST | /admin/save/driver |
| GET | /admin/find/driver |
| GET | /admin/find/all/drivers |
| DELETE | /admin/delete/driver |

#### Truck

| Method | Endpoint |
|----------|----------|
| POST | /admin/save/truck |
| GET | /admin/find/truck |
| GET | /admin/find/all/trucks |
| DELETE | /admin/delete/truck |

#### Carrier

| Method | Endpoint |
|----------|----------|
| POST | /admin/save/carrier |
| GET | /admin/find/carrier |
| GET | /admin/find/all/carriers |
| DELETE | /admin/delete/carrier |

#### Address

| Method | Endpoint |
|----------|----------|
| POST | /admin/save/address |
| GET | /admin/find/address |
| GET | /admin/find/all/addresses |
| DELETE | /admin/delete/address |

#### Order Operations

| Method | Endpoint |
|----------|----------|
| GET | /admin/find/all/orders |
| PATCH | /admin/assigntruckandcarriertodriver |
| PATCH | /admin/update/order/updateloading |
| PATCH | /admin/update/order/updateunloading |

---

## ⚙️ Installation & Setup

### Clone Repository

```bash
git clone https://github.com/your-username/logistics-management-system.git
```

### Navigate to Project

```bash
cd logistics-management-system
```

### Configure Database

Update `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/logistics_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Run Application

```bash
mvn spring-boot:run
```

Application will start on:

```bash
http://localhost:8080
```

---

## 🧪 Testing

Use Postman to test REST APIs.

Example:

```http
POST /customer/save
```

```json
{
  "customerName":"John",
  "mobileNumber":"9876543210",
  "email":"john@example.com"
}
```

---

## 📈 Future Enhancements

- JWT Authentication
- Role-Based Authorization
- Order Tracking Dashboard
- Email Notifications
- SMS Notifications
- Docker Deployment
- Microservices Architecture

---

## 👨‍💻 Author

**[VEERA REDDY KAYITHI]**

Spring Boot | Java Developer

LinkedIn: www.linkedin.com/in/veera-reddy-0a1808202
