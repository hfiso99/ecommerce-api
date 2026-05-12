# 🛒 E-Commerce REST API

A secure and scalable e-commerce backend built with **Java Spring Boot**, featuring JWT authentication, role-based access control, and full order management.

## 🚀 Tech Stack

- **Java 17** + **Spring Boot 4**
- **MySQL** + **Spring Data JPA** / Hibernate
- **JWT** — JSON Web Token authentication
- **Spring Security** — role-based access (USER / ADMIN)
- **Lombok** — clean and concise code
- **JUnit 5** + **Mockito** — unit testing
- **Maven** — dependency management

## ✨ Features

- ✅ User registration & login with JWT
- ✅ Role-based access control (USER / ADMIN)
- ✅ Products & Categories CRUD
- ✅ Order placement with automatic stock management
- ✅ Transactional order processing
- ✅ Unit tests with JUnit 5 + Mockito

## 📁 Project Structure
src/main/java/com/hafsa/ecommerce_api/
├── controller/     → REST endpoints
├── service/        → Business logic
├── repository/     → JPA interfaces
├── model/          → JPA entities
├── dto/            → Request/Response objects
├── security/       → JWT + Spring Security
## 🔌 API Endpoints

### Auth
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/api/auth/register` | Register new user | Public |
| POST | `/api/auth/login` | Login → get JWT token | Public |

### Products
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | `/api/products` | List all products | Public |
| GET | `/api/products/{id}` | Get product by ID | Public |
| POST | `/api/products` | Create product | ADMIN |
| PUT | `/api/products/{id}` | Update product | ADMIN |
| DELETE | `/api/products/{id}` | Delete product | ADMIN |

### Categories
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | `/api/categories` | List all categories | Public |
| POST | `/api/categories` | Create category | Public |

### Orders
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/api/orders` | Place an order | USER |
| GET | `/api/orders/my` | My orders history | USER |
| GET | `/api/orders/{id}` | Order details | USER |
| PUT | `/api/orders/{id}/status` | Update order status | ADMIN |

## ⚙️ Setup & Installation

### Prerequisites
- Java 17
- MySQL 8
- Maven

### Steps

**1 — Clone the repository**
```bash
git clone https://github.com/TON_USERNAME/ecommerce-api.git
cd ecommerce-api
```

**2 — Create the database**
```sql
CREATE DATABASE ecommerce_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

**3 — Configure application.properties**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
jwt.secret=your_secret_key
jwt.expiration=86400000
```

**4 — Run the application**
```bash
mvn spring-boot:run
```

**5 — Test with Postman**

Import the collection or test manually at `http://localhost:8080`

## 🧪 Running Tests
```bash
mvn test
```

## 👩‍💻 Author

**Hafsa Elmobarik**
- 📧 elmoubarikhafsa@gmail.com
- 💼 [LinkedIn](https://linkedin.com/in/hafsaelmobarik)
- 🎓 EMSI — Engineering in Computer Science & Networks