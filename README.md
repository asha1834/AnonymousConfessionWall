# Anonymous Confession Wall

## Overview

Anonymous Confession Wall is a full-stack web application that allows users to post confessions anonymously, optionally attach images or videos, and interact through likes and moderated comments. The platform includes a secure admin moderation system to ensure content quality and safety.

This project demonstrates real-world backend development concepts such as authentication, authorization, media handling, moderation workflows, and RESTful API design using Spring Boot.

---

## Features

### User Features

* Post anonymous confessions
* Upload images or videos with confessions
* Emoji support while composing posts
* Like confessions
* Add comments (subject to admin approval)
* Paginated confession wall

### Admin Features

* Secure admin login using JWT authentication
* View pending confessions with media preview
* Approve or reject confessions
* Moderate pending comments
* Delete approved confessions

---

## Technology Stack

### Backend

* Java 17
* Spring Boot
* Spring Data JPA (Hibernate)
* MySQL
* JWT-based authentication
* Multipart file upload

### Frontend

* HTML5
* CSS3 (custom styling)
* Vanilla JavaScript (Fetch API)

### Build & Tools

* Maven
* RESTful APIs
* Postman for API testing

---

## Project Structure

```
confession-wall/
├── src/main/java/com/confessionwall
│   ├── controller
│   ├── service
│   ├── repository
│   ├── model
│   ├── security
│   └── ConfessionWallApplication.java
│
├── src/main/resources
│   ├── static
│   │   ├── index.html
│   │   ├── post.html
│   │   ├── admin.html
│   │   ├── admin-login.html
│   │   └── style.css
│   └── application.properties
│
└── pom.xml
```

---

## Authentication & Security

* Admin authentication is implemented using JSON Web Tokens (JWT).
* Upon successful login, a JWT is issued and stored in the browser.
* All admin APIs are protected using a JWT filter.
* Unauthorized requests are blocked at the filter level.

---

## Media Handling

* Confession data and media files are submitted using multipart requests.
* Media files are stored on the server.
* Media metadata (type and path) is persisted in the database.
* The frontend dynamically renders images or videos based on media type.

---

## Core Concepts Implemented

* CRUD operations
* Pagination using Spring Data
* REST API design
* File upload and storage
* JWT authentication and authorization
* Admin-based content moderation
* CORS configuration for frontend-backend communication

---

## Configuration

Update the database configuration in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/confession_wall
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## How to Run the Project

1. Clone the repository
2. Create a MySQL database
3. Update `application.properties` with your database credentials
4. Run the Spring Boot application
5. Open `index.html` in a browser
6. Access the admin panel via `admin-login.html`

---

## Future Enhancements

* Cloud-based media storage
* Advanced reaction system
* Reporting and flagging mechanism
* User profiles with optional anonymity
* Improved UI theming

---

## Author

This project was developed as a learning-focused full-stack application to gain hands-on experience with Spring Boot, REST APIs, authentication, and moderation systems.

---

If you find this project useful, feel free to star the repository.
