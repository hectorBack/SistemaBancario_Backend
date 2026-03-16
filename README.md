# 🏦 Sistema Bancario - API Backend

Este es el núcleo del sistema bancario, desarrollado con **Java 17** y **Spring Boot**. Gestiona la persistencia de datos, la lógica de transferencias y la generación de estadísticas financieras.

## 🚀 Tecnologías Utilizadas
* **Java 17**
* **Spring Boot 3** (Spring Data JPA, Spring Security)
* **MySQL** (Base de Datos)
* **Lombok** (Para limpieza de código)
* **Maven** (Gestión de dependencias)

## 📋 Funcionalidades Principales
* **Gestión de Cuentas:** Consulta de saldos y detalles de cuentas por usuario.
* **Transferencias:** Validación de saldo, límites de monto ($100,000) y registro de movimientos.
* **Dashboard Stats:** Endpoints optimizados para gráficos de egresos y resúmenes consolidados.

## 🛠️ Instalación local
1. Clona el repositorio.
2. Configura tu base de datos MySQL en `src/main/resources/application.properties`.
3. Ejecuta `./mvnw spring-boot:run`.

---
*Desarrollado por [Héctor Salvador Servín Pérez](https://github.com/hectorBack)*