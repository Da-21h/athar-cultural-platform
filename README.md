# ATHAR – Cultural Tourism Discovery Platform (Historic Jeddah)

**Course:** CS3809 – Software Implementation Systems | **Instructor:** Dr. Ohoud Al-Zahrani

## Overview
ATHAR is a Java-based Spring Boot web application that helps cultural tourists and local explorers discover Historic Jeddah (Al-Balad), receive personalized journey recommendations based on their interests and available time, track visits, and earn digital cultural passport stamps.

## Tech Stack
- **Backend:** Java 21, Spring Boot 4.2.0, Spring MVC, Spring Security (BCrypt), Spring Data JPA
- **Frontend:** Thymeleaf, HTML5, CSS3, Bootstrap 5, Bootstrap Icons
- **Database:** MariaDB (`athar_db`)
- **Testing & Build:** JUnit 5, Spring Boot Test (MockMvc), Maven

## Setup and Deployment Instructions
1. Start **MySQL/MariaDB** in XAMPP.
2. Open `http://localhost/phpmyadmin` and import `sql/athar_db.sql`.
3. Open the project in **Eclipse** (`File -> Import -> Maven -> Existing Maven Projects`).
4. Configure `src/main/resources/application.properties` if your MariaDB username/password differs from `root` / empty.
5. Run `AtharApplication.java` (`Run As -> Java Application`).
6. Open `http://localhost:8081` in your browser.

## Demo Accounts
- **User:** `sara@athar.sa` / `123456`
- **Admin:** `admin@athar.sa` / `123456`

## Running Tests
Right-click `src/test/java/com/athar/AtharAllTests.java` in Eclipse -> `Run As -> JUnit Test`.
