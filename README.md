# 🛰️ Ogero Project — Spring Boot • PostgreSQL • JWT

[![Java](https://img.shields.io/badge/Java-21+-orange.svg)](https://adoptium.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6AAD3D.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15%2B-336791.svg)](https://www.postgresql.org/)
[![JWT](https://img.shields.io/badge/Auth-JWT-blue.svg)](https://jwt.io)
[![Build](https://img.shields.io/badge/Build-Maven-C71A36.svg)](https://maven.apache.org/)
[![IDE](https://img.shields.io/badge/IDE-NetBeans-1B6AC6.svg)](https://netbeans.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-black.svg)](#license)

A production-ready **Spring Boot** backend for user/role/permission management with **JWT authentication**, **PostgreSQL** storage, and clean **REST APIs**.  
Includes Swagger UI for instant testing.

---

## ✨ Features
- 🔐 **JWT** login & refresh-ready structure
- 👤 **Users / Roles / Permissions** (clean layered architecture)
- 🗄️ **PostgreSQL** via Spring Data JPA & HikariCP
- 📚 **Swagger UI** docs at `/swagger-ui/index.html`
- 🧰 Global exception handling & request logging
- 🚀 Ready for Docker/Cloud packaging (Maven)

---

## 📁 Project Structure
src/main/java/lb/gov/ogero/ogero_api
├── auth/                 # JWT filter, service, DTOs, controllers
├── common/               # Exceptions, data loader, helpers
├── config/               # Security & OpenAPI config
├── controller/           # Public endpoints (hello/ping)
├── permission/           # Permission entity + CRUD
├── role/                 # Role entity + CRUD
└── user/                 # User entity, repo, service
src/main/resources
└── application.properties

