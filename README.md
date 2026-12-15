# Shopping Cart

A Java web shopping cart built with JSP and Servlets on Apache Tomcat, backed by PostgreSQL.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Tomcat](https://img.shields.io/badge/Tomcat-F8DC75?style=flat&logo=apachetomcat&logoColor=black)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat&logo=postgresql&logoColor=white)

## Features

- **Register and log in** as a customer
- **Role-based access** through a custom JAAS login module (`BytesLoungeLoginModule`) and Tomcat's `JAASRealm`
- **Admin dashboard** to add, update and remove products
- **Purchases**: customers browse items and buy them, and each purchase is recorded

## Project structure

```
index.html, login.html, register.html   Public pages
Admin.jsp, admin/                        Admin pages
user/, viewItems.jsp                     Customer pages
WEB-INF/classes/com/controller/          Servlets (login, logout, register, admin CRUD, purchase)
WEB-INF/classes/com/db/                  Database access (DbConfig, Database, PurchaseData)
WEB-INF/classes/*Principal.java          JAAS user and role principals
META-INF/context.xml                     JAAS realm configuration
```

## Configuration

Database credentials are read from environment variables, not stored in code:

| Variable | Default | Used for |
|---|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5433/application` | Users, items and purchases |
| `DB_USER` | `postgres` | |
| `DB_PASSWORD` | *(empty)* | |
| `AUTH_DB_URL` | `jdbc:postgresql://localhost:5433/yugi` | JAAS login and roles |
| `AUTH_DB_USER` | `postgres` | |
| `AUTH_DB_PASSWORD` | *(empty)* | |

Set them in Tomcat's `bin/setenv.sh` (or `setenv.bat` on Windows), for example:

```bash
export DB_USER=postgres
export DB_PASSWORD=your-password
```

## Running

1. Install Apache Tomcat and the PostgreSQL JDBC driver (put the driver jar in Tomcat's `lib/`).
2. Copy this folder into Tomcat's `webapps/`.
3. Compile the sources in `WEB-INF/classes` against `servlet-api.jar`.
4. Start Tomcat and open `http://localhost:8080/shopping-cart/`.
