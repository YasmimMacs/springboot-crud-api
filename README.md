# Spring Boot REST API

A complete Spring Boot REST API with CRUD operations, CORS support, schema validation, and HTTP Basic authentication.

## Running the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080` by default.

## API Endpoints

### Health Check (Unprotected)
- **GET** `/health` - Returns `{ "status": "ok" }`

### Client Endpoints (Protected - Requires Authentication)
All `/clients` endpoints require HTTP Basic authentication:
- Username: `student`
- Password: `Passw0rd!`

- **GET** `/clients` - List all clients
- **GET** `/clients/{id}` - Get a client by ID
- **POST** `/clients` - Create a new client
- **PUT** `/clients/{id}` - Update a client
- **DELETE** `/clients/{id}` - Delete a client
- **OPTIONS** `/clients/**` - CORS preflight (no auth required)

## Example Insomnia Requests

### 1. Health Check (No Authentication)
```
GET http://localhost:8080/health
```

### 2. Create Client
```
POST http://localhost:8080/clients
Authorization: Basic (Base64 encoded "student:Passw0rd!")
Content-Type: application/json

Body:
{
  "name": "John Doe",
  "email": "john.doe@example.com"
}
```

### 3. Get All Clients
```
GET http://localhost:8080/clients
Authorization: Basic (Base64 encoded "student:Passw0rd!")
```

### 4. Get Client by ID
```
GET http://localhost:8080/clients/1
Authorization: Basic (Base64 encoded "student:Passw0rd!")
```

### 5. Update Client
```
PUT http://localhost:8080/clients/1
Authorization: Basic (Base64 encoded "student:Passw0rd!")
Content-Type: application/json

Body:
{
  "name": "Jane Doe",
  "email": "jane.doe@example.com"
}
```

### 6. Delete Client
```
DELETE http://localhost:8080/clients/1
Authorization: Basic (Base64 encoded "student:Passw0rd!")
```

## Insomnia Setup Instructions

1. In Insomnia, create a new request
2. Set the method (GET, POST, PUT, DELETE)
3. Enter the URL (e.g., `http://localhost:8080/clients`)
4. Go to the **Auth** tab
5. Select **Basic Auth**
6. Enter:
   - Username: `student`
   - Password: `Passw0rd!`
7. For POST/PUT requests, go to the **Body** tab:
   - Select **JSON**
   - Enter the JSON body (see examples above)

## Validation Rules

- **name**: Required, minimum 2 characters
- **email**: Required, must be a valid email format

## CORS Configuration

The API allows requests from:
- `http://localhost:3000`
- `http://localhost:5173`

Allowed methods: GET, POST, PUT, DELETE, OPTIONS
Allowed headers: Authorization, Content-Type
Credentials: Enabled
