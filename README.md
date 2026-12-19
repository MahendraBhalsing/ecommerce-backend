# 🛒 E-Commerce Backend API

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-brightgreen) ![MySQL](https://img.shields.io/badge/MySQL-8-blue) ![Docker](https://img.shields.io/badge/Docker-ready-blue) ![JWT](https://img.shields.io/badge/Auth-JWT-purple)

A production-style e-commerce REST API built with **Java 17 + Spring Boot 3** — JWT authentication, role-based access, product catalog with search & pagination, cart, and order management, all documented with Swagger and runnable with one Docker command.

## ✨ Features
- **Auth:** Register/login with BCrypt-hashed passwords and stateless JWT tokens; `USER` / `ADMIN` roles
- **Products:** Public listing with search, category filter and pagination; admin-only create/update/delete
- **Categories:** Public list, admin create
- **Cart:** Add/update/remove items with stock validation and live totals
- **Orders:** Place order from cart (stock decremented, price snapshot saved), order history, status flow `PLACED → PAID → SHIPPED → DELIVERED`
- **Payments:** Razorpay integration stub with step-by-step TODOs (test-mode order creation + webhook signature verification)
- **Quality:** DTOs everywhere (entities never exposed), bean validation, consistent error format, seed data on first run
- **Docs:** Swagger UI with JWT "Authorize" button

## 🧱 Tech Stack
Java 17 · Spring Boot 3.3 · Spring Security · Spring Data JPA/Hibernate · MySQL 8 · JJWT · springdoc-openapi · Lombok · Docker

## 🏗️ Architecture
```
Client (Postman / Frontend)
        │  Bearer JWT
        ▼
┌──────────────────────────────┐
│  JwtAuthFilter → Controllers │  Auth · Products · Admin · Cart · Orders · Payments
│        Services              │  business rules (stock, totals, ownership)
│        Repositories (JPA)    │
└──────────────┬───────────────┘
               ▼
           MySQL 8
```

## 🚀 Quick Start (Docker)
```bash
git clone <your-repo-url>
cd ecommerce-backend
docker compose up --build
```
That's it — MySQL and the app start together, tables are created, and sample data is seeded.

- **API base:** http://localhost:8080
- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **Seeded admin (dev only):** `admin@java-with-mahendra.dev` / `admin123`
  Override with `ADMIN_EMAIL` / `ADMIN_PASSWORD` env vars. Never use defaults in production.

### Run locally without Docker
1. Start MySQL 8 and create a database/user (or let the app create the DB).
2. Set env vars if your credentials differ: `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET` (≥32 chars).
3. `./mvnw spring-boot:run` (or `mvn spring-boot:run` if Maven is installed).

## 🔌 Sample Requests
```bash
# Register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Mahendra","email":"mahendra@example.com","password":"secret123"}'
# → { "token": "eyJ...", "tokenType": "Bearer", ... }

# Browse products (public)
curl "http://localhost:8080/api/products?search=java&page=0&size=12"

# Add to cart (JWT required)
curl -X POST http://localhost:8080/api/cart/items \
  -H "Authorization: Bearer <token>" -H "Content-Type: application/json" \
  -d '{"productId":1,"quantity":2}'

# Place order from cart
curl -X POST http://localhost:8080/api/orders -H "Authorization: Bearer <token>"

# Admin: create product
curl -X POST http://localhost:8080/api/admin/products \
  -H "Authorization: Bearer <admin-token>" -H "Content-Type: application/json" \
  -d '{"name":"USB-C Hub","description":"7-in-1","price":1999.00,"stock":25,"categoryId":1}'
```

## 📚 API Overview
| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Create account, returns JWT |
| POST | `/api/auth/login` | Public | Login, returns JWT |
| GET | `/api/products?search&category&page&size` | Public | Search/filter/paginate products |
| GET | `/api/products/{id}` | Public | Product details |
| GET | `/api/categories` | Public | List categories |
| POST/PUT/DELETE | `/api/admin/products[/{id}]` | ADMIN | Manage products |
| POST | `/api/admin/categories` | ADMIN | Create category |
| GET | `/api/cart` | USER | View cart + total |
| POST/PUT/DELETE | `/api/cart/items[/{id}]` | USER | Manage cart items |
| POST | `/api/orders` | USER | Place order from cart |
| GET | `/api/orders/my`, `/api/orders/{id}` | USER | Order history/details |
| POST | `/api/payments/create-order`, `/api/payments/webhook` | USER / Public* | Razorpay (stub — see TODOs) |

\* Webhook is signature-verified, not JWT-authenticated.

## 🗺️ Roadmap / TODOs
- [ ] Razorpay test-mode payments + webhook verification (see `PaymentController`)
- [ ] Refresh tokens + logout blacklist
- [ ] Flyway migrations instead of `ddl-auto: update`
- [ ] Unit/integration tests with Testcontainers
- [ ] Deploy live demo (Render/Railway) + Postman collection
- [ ] Product image upload (S3/Cloudinary)

## 👨‍💻 Author
**Built by Mahendra Bhalsing — Java Backend Developer**
Daily Java & Spring Boot concepts on Instagram: [@java.with.mahendra](https://www.instagram.com/java.with.mahendra/)
