# 🔗 LinkVault – URL Shortener

LinkVault is a URL shortening application built using **Java, Spring Boot, and PostgreSQL**. It converts long URLs into short, easy-to-share links and redirects users to the original URL when they access the shortened link.

The application uses **Base62 encoding with database-generated IDs** to create short codes and stores URL information in PostgreSQL.

## 🚀 Features

- **URL Shortening:** Convert long URLs into compact, shareable links.
- **Base62 Encoding:** Generate short codes from auto-incremented database IDs.
- **URL Redirection:** Redirect users to the original URL using HTTP 302.
- **PostgreSQL Integration:** Store and retrieve URL records using a relational database.
- **URL Expiration:** Support expiration dates for shortened URLs.
- **URL Activation Status:** Check whether a shortened URL is active.
- **Click Tracking:** Maintain a click count for shortened URLs.
- **REST API:** Create and access shortened URLs through REST endpoints.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming language |
| Spring Boot | Backend application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database interaction |
| Hibernate | ORM and entity mapping |
| PostgreSQL | Relational database |
| Maven | Build and dependency management |
| Docker | PostgreSQL container environment |
| Postman | API testing |
| Git & GitHub | Version control |

## 🏗️ Architecture

```text
             Client / Postman
                    |
                    v
             URL Controller
                    |
                    v
              URL Service
              /         \
             v           v
        Base62 Utility  Repository
                           |
                           v
                      PostgreSQL
```

### Project Layers

- **Controller:** Handles incoming HTTP requests and API responses.
- **Service:** Implements URL creation, Base62 encoding, expiration checks, click tracking, and redirection logic.
- **Repository:** Performs database operations using Spring Data JPA.
- **Entity:** Represents URL records stored in PostgreSQL.
- **DTO:** Transfers request and response data.
- **Base62 Utility:** Converts numeric database IDs into short alphanumeric codes.

## 📁 Project Structure

```text
LinkVault/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── linkvault/
│       │           ├── controller/
│       │           │   └── UrlController.java
│       │           ├── dto/
│       │           │   ├── CreateUrlRequest.java
│       │           │   └── UrlResponse.java
│       │           ├── entity/
│       │           │   └── UrlEntity.java
│       │           ├── repository/
│       │           │   └── UrlRepository.java
│       │           ├── service/
│       │           │   └── UrlService.java
│       │           ├── util/
│       │           │   └── Base62.java
│       │           └── LinkVaultApplication.java
│       │
│       └── resources/
│           └── application.properties
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitignore
└── README.md
```

## ⚙️ Installation and Setup

### Prerequisites

Make sure you have installed:

- Java 21 or compatible version
- Maven (or use the included Maven Wrapper)
- PostgreSQL 17
- Docker Desktop (optional, for running PostgreSQL in a container)
- Postman

### 1. Clone the Repository

```bash
git clone https://github.com/SiddarthaGurrala/LinkVault-URL-Shortener.git
```

### 2. Navigate to the Project

```bash
cd LinkVault-URL-Shortener
```

### 3. Start PostgreSQL

If using Docker, run:

```bash
docker run --name linkvault-postgres -e POSTGRES_DB=linkvault -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -p 5433:5432 -v linkvault_pgdata:/var/lib/postgresql/data -d postgres:17
```

### 4. Configure Database Connection

Update `src/main/resources/application.properties`:

```properties
spring.application.name=linkvault

spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5433/linkvault}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:postgres}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

For production or public repositories, configure credentials using environment variables instead of committing real passwords.

### 5. Run the Application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## 🔌 API Endpoints

### 1. Create a Short URL

**Endpoint:**

```http
POST /api/v1/urls
```

**Request Body:**

```json
{
  "originalUrl": "https://www.google.com",
  "expireAt": "2027-01-01T10:00:00"
}
```

**Example Response:**

```json
{
  "id": 1,
  "originalUrl": "https://www.google.com",
  "shortCode": "1",
  "expireAt": "2027-01-01T10:00:00",
  "active": true,
  "clickCount": 0,
  "createdAt": "2026-12-04T10:00:00"
}
```

*The response values are illustrative.*

### 2. Redirect to Original URL

**Endpoint:**

```http
GET /api/v1/urls/{shortCode}
```

**Example:**

```http
GET http://localhost:8080/api/v1/urls/1
```

The application returns an HTTP 302 redirect to the original URL if the shortened URL is valid and active.

## 🔢 Base62 Encoding

LinkVault uses Base62 encoding to convert database-generated numeric IDs into short alphanumeric codes.

**Character Set:**

```text
0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ
```

**Example:**

```text
Database ID: 125
Base62 Code: 21
```

The Base62 utility supports both encoding and decoding, allowing the application to map short codes back to database IDs.

## 🧪 Testing

The REST APIs can be tested using Postman.

Test the following:

- Create a shortened URL.
- Redirect to the original URL.
- Check expiration behavior.
- Check inactive URL behavior.
- Verify click count updates.
- Verify database records in PostgreSQL.

## 🎯 Future Enhancements

- Custom short URL aliases.
- User authentication and URL ownership.
- URL analytics dashboard.
- QR code generation.
- Rate limiting and abuse prevention.
- Frontend dashboard using React.
- Deployment to a cloud platform.
- API documentation using Swagger/OpenAPI.

## 👨‍💻 Author

**Siddartha Gurrala**

GitHub: [SiddarthaGurrala](https://github.com/SiddarthaGurrala)

## 📄 License

This project is intended for educational and development purposes. A license can be added if the project is distributed publicly.
