# Product Management API

This is a RESTful API for managing products in an inventory system. It provides endpoints to create, read, update, and delete products with various filtering options.

## Table of Contents
- [Technologies Used](#technologies-used)
- [Setup](#setup)
- [API Endpoints](#api-endpoints)
- [Data Models](#data-models)
- [Error Handling](#error-handling)
- [Contributing](#contributing)

## Technologies Used

- Java 17+
- Spring Boot 3.x
- Spring Data JPA
- Hibernate Validator
- Maven
- Lombok
- H2/MySQL Database

## Setup

1. Clone the repository
2. Run `mvn clean install` to build the project
3. Run `mvn spring-boot:run` to start the application
4. The API will be accessible at `http://localhost:8080`

## API Endpoints

All API endpoints are prefixed with `/api/products`.

### Get all products

```
GET /api/products
```

Returns a list of all products.

#### Response
```json
[
  {
    "id": 1,
    "nom": "Ordinateur portable",
    "description": "PC portable 15 pouces",
    "prix": 899.99,
    "quantiteStock": 15,
    "categorie": "Électronique",
    "actif": true,
    "dateCreation": "2024-01-15T10:30:00",
    "dateModification": "2024-01-15T10:30:00"
  }
]
```

### Get a specific product

```
GET /api/products/{id}
```

Returns a specific product by ID.

#### Response
```json
{
  "id": 1,
  "nom": "Ordinateur portable",
  "description": "PC portable 15 pouces",
  "prix": 899.99,
  "quantiteStock": 15,
  "categorie": "Électronique",
  "actif": true,
  "dateCreation": "2024-01-15T10:30:00",
  "dateModification": "2024-01-15T10:30:00"
}
```

#### Error Responses
- 404 Not Found: Product with given ID doesn't exist

### Create a new product

```
POST /api/products
```

Creates a new product.

#### Request Body
```json
{
  "nom": "Smartphone",
  "description": "Téléphone haut de gamme",
  "prix": 699.99,
  "quantiteStock": 50,
  "categorie": "Électronique",
  "actif": true
}
```

#### Response
```json
{
  "id": 2,
  "nom": "Smartphone",
  "description": "Téléphone haut de gamme",
  "prix": 699.99,
  "quantiteStock": 50,
  "categorie": "Électronique",
  "actif": true,
  "dateCreation": "2024-01-15T10:30:00",
  "dateModification": "2024-01-15T10:30:00"
}
```

#### Error Responses
- 400 Bad Request: Invalid request data

### Update an existing product

```
PUT /api/products/{id}
```

Updates an existing product.

#### Request Body
```json
{
  "nom": "Smartphone Pro",
  "description": "Téléphone haut de gamme amélioré",
  "prix": 799.99,
  "quantiteStock": 30,
  "categorie": "Électronique",
  "actif": true
}
```

#### Response
```json
{
  "id": 2,
  "nom": "Smartphone Pro",
  "description": "Téléphone haut de gamme amélioré",
  "prix": 799.99,
  "quantiteStock": 30,
  "categorie": "Électronique",
  "actif": true,
  "dateCreation": "2024-01-15T10:30:00",
  "dateModification": "2024-01-16T14:45:00"
}
```

#### Error Responses
- 404 Not Found: Product with given ID doesn't exist
- 400 Bad Request: Invalid request data

### Delete a product

```
DELETE /api/products/{id}
```

Deletes a product by ID.

#### Response
- 204 No Content: Product successfully deleted

#### Error Responses
- 404 Not Found: Product with given ID doesn't exist

### Get products by category

```
GET /api/products/categorie/{categorie}
```

Returns products filtered by category.

#### Response
```json
[
  {
    "id": 1,
    "nom": "Ordinateur portable",
    "description": "PC portable 15 pouces",
    "prix": 899.99,
    "quantiteStock": 15,
    "categorie": "Électronique",
    "actif": true,
    "dateCreation": "2024-01-15T10:30:00",
    "dateModification": "2024-01-15T10:30:00"
  },
  {
    "id": 2,
    "nom": "Smartphone Pro",
    "description": "Téléphone haut de gamme amélioré",
    "prix": 799.99,
    "quantiteStock": 30,
    "categorie": "Électronique",
    "actif": true,
    "dateCreation": "2024-01-15T10:30:00",
    "dateModification": "2024-01-16T14:45:00"
  }
]
```

### Get active products

```
GET /api/products/actifs
```

Returns only active products.

#### Response
```json
[
  {
    "id": 1,
    "nom": "Ordinateur portable",
    "description": "PC portable 15 pouces",
    "prix": 899.99,
    "quantiteStock": 15,
    "categorie": "Électronique",
    "actif": true,
    "dateCreation": "2024-01-15T10:30:00",
    "dateModification": "2024-01-15T10:30:00"
  }
]
```

## Data Models

### Product Entity

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| id | Long | No (auto-generated) | Unique identifier |
| nom | String | Yes | Product name (max 100 chars) |
| description | String | No | Product description (max 500 chars) |
| prix | BigDecimal | Yes | Price in EUR (must be > 0) |
| quantiteStock | Integer | Yes | Stock quantity (must be >= 0) |
| categorie | String | No | Category (max 50 chars) |
| actif | Boolean | Yes | Active status |
| dateCreation | LocalDateTime | No (auto-generated) | Creation timestamp |
| dateModification | LocalDateTime | No (auto-generated) | Last modification timestamp |

### CreateProductRequest

Used for creating/updating products:

| Field | Type | Required | Constraints |
|-------|------|----------|-------------|
| nom | String | Yes | Not blank, max 100 chars |
| description | String | No | Max 500 chars |
| prix | BigDecimal | Yes | Not null, > 0 |
| quantiteStock | Integer | Yes | >= 0 |
| categorie | String | No | Max 50 chars |
| actif | Boolean | Yes | Default: true |

## Error Handling

The API uses standard HTTP status codes to indicate the success or failure of requests:

| Status Code | Description |
|-------------|-------------|
| 200 | Success - GET, PUT requests |
| 201 | Success - POST requests |
| 204 | Success - DELETE requests |
| 400 | Bad Request - Invalid request data |
| 404 | Not Found - Resource doesn't exist |
| 500 | Internal Server Error - Unexpected server error |

Error responses follow this format:
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Produit non trouvé avec l'id: 1",
  "path": "/api/products/1"
}
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request
