# BlackMarket

A Java web e-commerce application built with **Java 21**, **Jakarta Servlets & JSP**, **Hibernate ORM**, **MySQL**, and **Apache Tomcat 11**.

---

## Features

* **Authentication & Session Management:** User signup, login, logout, session tracking (`WebSessionListener`), and route protection via `Authentication` filter.
* **Admin Panel:** Create and manage product categories and products (`add-category.jsp`, `add-product.jsp`).
* **Product Browsing & Cart:** Browse available products (`home.jsp`, `products.jsp`) and manage items in a persistent shopping cart (`usercart.jsp`).
* **Cards & Payments:** Add payment cards (`add-card.jsp`), update card balances, process payments (`PaymentHandler`), and complete checkout (`checkout.jsp`).
* **Order History:** Track completed orders (`orders.jsp`).

---

## Tech Stack

* **Language:** Java 21
* **Build Tool:** Apache Maven 4 (`4.0.0-rc-7`)
* **Web Server:** Apache Tomcat 11
* **ORM:** Hibernate
* **Database:** MySQL
* **Frontend:** JSP, CSS (`global.css`)
* **Containerization:** Docker (Multi-stage build)

---

## REQUIRED

---

hibernate.connection.driver_class=com.mysql.cj.jdbc.Driver
hibernate.connection.url=jdbc:mysql://host.docker.internal/schema_name
hibernate.connection.username=username
hibernate.connection.password=password
hibernate.hbm2ddl.auto=validate
hibernate.dialect=org.hibernate.dialect.MySQLDialect
---

## Project Structure

```text
BlackMarket/
├── Dockerfile
├── pom.xml
└── src/
    └── main/
        ├── java/org/utsav/web/
        │   ├── api/            # Servlets (admin, auth, transaction, user)
        │   ├── dao/            # DAO interfaces & Hibernate implementations
        │   ├── entity/         # JPA/Hibernate entity classes
        │   └── utils/          # Authentication filter & web listeners
        ├── resources/
        │   └── hibernate.properties
        └── webapp/             # JSP pages, global.css, WEB-INF/web.xml