# 🍽 Food Expiry Management System

A full-stack Spring Boot application designed to manage food items and track their expiry dates with automated email alerts.  
This project helps reduce food wastage by notifying users before items expire.

---

## 🚀 Features

- Add new food items with expiry date
- Update existing food items
- Delete food items
- View all food items
- View expired food items
- Automatic email alerts before expiry
- Scheduled daily expiry check
- Responsive Bootstrap UI

---

## 🛠 Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Spring Mail
- Maven
- HTML, CSS, Bootstrap
- JavaScript

---

## 📂 Project Structure

src
├── main
│ ├── java
│ │ └── com.example.demo
│ │ ├── controller
│ │ ├── service
│ │ ├── repository
│ │ ├── scheduler
│ │ └── entity
│ └── resources
│ ├── static
│ │ └── index.html
│ └── application.properties
└── test


---

## ⚙️ Configuration

### 🔹 Database Configuration (MySQL)

Add the following in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fooddb
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

Email Configuration (Gmail SMTP)
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
