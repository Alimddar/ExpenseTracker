# Expense Tracker API Documentation

## Overview

The Expense Tracker is a RESTful API built with Spring Boot that provides comprehensive expense management capabilities. It allows users to track expenses, organize them by categories, and generate various statistics.

**Base URL:** `http://localhost:8080`

**API Version:** 1.0

**Technology Stack:**
- Java 21
- Spring Boot 3.5.7
- Spring Data JPA
- SQLite Database

## Data Models

### Category

Represents an expense category.

```json
{
  "id": 1,
  "name": "Food",
  "description": "Food and groceries expenses",
  "expenses": []
}
```

**Fields:**
- `id` (Long): Unique identifier, auto-generated
- `name` (String): Category name, required, must be unique
- `description` (String): Category description, optional
- `expenses` (List): List of expenses in this category

### Expense

Represents an individual expense.

```json
{
  "id": 1,
  "description": "Lunch at restaurant",
  "amount": 25.50,
  "date": "2025-11-11T12:30:00",
  "category": {
    "id": 1,
    "name": "Food",
    "description": "Food and groceries expenses"
  }
}
```

**Fields:**
- `id` (Long): Unique identifier, auto-generated
- `description` (String): Expense description, required
- `amount` (Double): Expense amount, required
- `date` (LocalDateTime): Timestamp of the expense, auto-generated if not provided
- `category` (Category): Associated category, required

## API Endpoints

### Category Endpoints

#### 1. Get All Categories

Retrieves all categories.

**Request:**
```
GET /api/categories
```

**Response:**
- Status: `200 OK`
- Body: Array of Category objects

**Example Response:**
```json
[
  {
    "id": 1,
    "name": "Food",
    "description": "Food and groceries expenses"
  },
  {
    "id": 2,
    "name": "Transport",
    "description": "Transportation expenses"
  }
]
```

---

#### 2. Get Category by ID

Retrieves a specific category by its ID.

**Request:**
```
GET /api/categories/{id}
```

**Path Parameters:**
- `id` (Long): Category ID

**Response:**
- Status: `200 OK` - Category found
- Status: `404 Not Found` - Category not found
- Body: Category object

**Example Response:**
```json
{
  "id": 1,
  "name": "Food",
  "description": "Food and groceries expenses"
}
```

---

#### 3. Create Category

Creates a new category.

**Request:**
```
POST /api/categories
```

**Request Body:**
```json
{
  "name": "Entertainment",
  "description": "Entertainment and leisure expenses"
}
```

**Response:**
- Status: `201 Created` - Category created successfully
- Status: `400 Bad Request` - Invalid data or duplicate category name
- Body: Created Category object

**Example Response:**
```json
{
  "id": 3,
  "name": "Entertainment",
  "description": "Entertainment and leisure expenses"
}
```

---

#### 4. Update Category

Updates an existing category.

**Request:**
```
PUT /api/categories/{id}
```

**Path Parameters:**
- `id` (Long): Category ID

**Request Body:**
```json
{
  "name": "Entertainment",
  "description": "Updated description for entertainment"
}
```

**Response:**
- Status: `200 OK` - Category updated successfully
- Status: `404 Not Found` - Category not found
- Body: Updated Category object

**Example Response:**
```json
{
  "id": 3,
  "name": "Entertainment",
  "description": "Updated description for entertainment"
}
```

---

#### 5. Delete Category

Deletes a category and all associated expenses.

**Request:**
```
DELETE /api/categories/{id}
```

**Path Parameters:**
- `id` (Long): Category ID

**Response:**
- Status: `200 OK` - Category deleted successfully
- Status: `404 Not Found` - Category not found

**Note:** This operation cascades and deletes all expenses associated with this category.

---

### Expense Endpoints

#### 6. Get All Expenses

Retrieves all expenses.

**Request:**
```
GET /api/expenses
```

**Response:**
- Status: `200 OK`
- Body: Array of Expense objects

**Example Response:**
```json
[
  {
    "id": 1,
    "description": "Lunch at restaurant",
    "amount": 25.50,
    "date": "2025-11-11T12:30:00",
    "category": {
      "id": 1,
      "name": "Food",
      "description": "Food and groceries expenses"
    }
  },
  {
    "id": 2,
    "description": "Bus ticket",
    "amount": 2.50,
    "date": "2025-11-11T08:00:00",
    "category": {
      "id": 2,
      "name": "Transport",
      "description": "Transportation expenses"
    }
  }
]
```

---

#### 7. Get Expense by ID

Retrieves a specific expense by its ID.

**Request:**
```
GET /api/expenses/{id}
```

**Path Parameters:**
- `id` (Long): Expense ID

**Response:**
- Status: `200 OK` - Expense found
- Status: `404 Not Found` - Expense not found
- Body: Expense object

**Example Response:**
```json
{
  "id": 1,
  "description": "Lunch at restaurant",
  "amount": 25.50,
  "date": "2025-11-11T12:30:00",
  "category": {
    "id": 1,
    "name": "Food",
    "description": "Food and groceries expenses"
  }
}
```

---

#### 8. Create Expense

Creates a new expense.

**Request:**
```
POST /api/expenses
```

**Request Body:**
```json
{
  "description": "Movie tickets",
  "amount": 30.00,
  "category": {
    "id": 3
  }
}
```

**Note:** You only need to provide the category ID. The date will be auto-generated if not provided.

**Response:**
- Status: `201 Created` - Expense created successfully
- Status: `400 Bad Request` - Invalid data or category not found
- Body: Created Expense object

**Example Response:**
```json
{
  "id": 3,
  "description": "Movie tickets",
  "amount": 30.00,
  "date": "2025-11-11T14:30:00",
  "category": {
    "id": 3,
    "name": "Entertainment",
    "description": "Entertainment and leisure expenses"
  }
}
```

---

#### 9. Update Expense

Updates an existing expense.

**Request:**
```
PUT /api/expenses/{id}
```

**Path Parameters:**
- `id` (Long): Expense ID

**Request Body:**
```json
{
  "description": "Updated description",
  "amount": 35.00,
  "category": {
    "id": 3
  }
}
```

**Response:**
- Status: `200 OK` - Expense updated successfully
- Status: `404 Not Found` - Expense not found
- Body: Updated Expense object

**Example Response:**
```json
{
  "id": 3,
  "description": "Updated description",
  "amount": 35.00,
  "date": "2025-11-11T14:30:00",
  "category": {
    "id": 3,
    "name": "Entertainment",
    "description": "Entertainment and leisure expenses"
  }
}
```

---

#### 10. Delete Expense

Deletes a specific expense.

**Request:**
```
DELETE /api/expenses/{id}
```

**Path Parameters:**
- `id` (Long): Expense ID

**Response:**
- Status: `200 OK` - Expense deleted successfully
- Status: `404 Not Found` - Expense not found

---

#### 11. Get Expenses by Category

Retrieves all expenses for a specific category.

**Request:**
```
GET /api/expenses/category/{categoryId}
```

**Path Parameters:**
- `categoryId` (Long): Category ID

**Response:**
- Status: `200 OK` - Expenses retrieved successfully
- Status: `404 Not Found` - Category not found
- Body: Array of Expense objects

**Example Response:**
```json
[
  {
    "id": 1,
    "description": "Lunch at restaurant",
    "amount": 25.50,
    "date": "2025-11-11T12:30:00",
    "category": {
      "id": 1,
      "name": "Food",
      "description": "Food and groceries expenses"
    }
  },
  {
    "id": 4,
    "description": "Groceries",
    "amount": 45.00,
    "date": "2025-11-10T18:00:00",
    "category": {
      "id": 1,
      "name": "Food",
      "description": "Food and groceries expenses"
    }
  }
]
```

---

### Statistics Endpoints

#### 12. Get Overall Statistics

Retrieves overall expense statistics including total and average amounts.

**Request:**
```
GET /api/expenses/statistics
```

**Response:**
- Status: `200 OK`
- Body: Statistics object

**Example Response:**
```json
{
  "totalExpenses": 103.00,
  "averageExpense": 25.75,
  "expenseCount": 4
}
```

---

#### 13. Get Daily Statistics

Retrieves statistics for expenses made today.

**Request:**
```
GET /api/expenses/statistics/daily
```

**Response:**
- Status: `200 OK`
- Body: Statistics object

**Example Response:**
```json
{
  "dailyTotal": 58.00,
  "dailyCount": 2,
  "date": "2025-11-11"
}
```

---

#### 14. Get Monthly Statistics

Retrieves statistics for expenses in the current month.

**Request:**
```
GET /api/expenses/statistics/monthly
```

**Response:**
- Status: `200 OK`
- Body: Statistics object

**Example Response:**
```json
{
  "monthlyTotal": 103.00,
  "monthlyCount": 4,
  "month": "November",
  "year": 2025
}
```

---

#### 15. Get Category Statistics

Retrieves total expenses grouped by category.

**Request:**
```
GET /api/expenses/statistics/by-category
```

**Response:**
- Status: `200 OK`
- Body: Map of category names to total amounts

**Example Response:**
```json
{
  "Food": 70.50,
  "Transport": 2.50,
  "Entertainment": 30.00
}
```

---

## Error Handling

The API uses standard HTTP status codes to indicate success or failure:

- `200 OK` - Request succeeded
- `201 Created` - Resource created successfully
- `400 Bad Request` - Invalid request data
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server error

Error responses include a message describing the error:

```json
"Category with name 'Food' already exists"
```

or

```json
"Expense not found with id: 10"
```

## CORS Configuration

The API is configured to accept requests from:
- `http://localhost:3001`

To modify CORS settings, update the `@CrossOrigin` annotation in the controller classes.

## Database

The application uses SQLite database for data persistence. The database file `expense_tracker.db` is automatically created in the backend project root directory on first run.

## Usage Examples

### Example 1: Create Category and Add Expense

1. Create a category:
```bash
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{"name":"Food","description":"Food expenses"}'
```

2. Create an expense:
```bash
curl -X POST http://localhost:8080/api/expenses \
  -H "Content-Type: application/json" \
  -d '{"description":"Lunch","amount":15.50,"category":{"id":1}}'
```

### Example 2: Get Statistics

```bash
curl http://localhost:8080/api/expenses/statistics
```

### Example 3: Filter Expenses by Category

```bash
curl http://localhost:8080/api/expenses/category/1
```

### Example 4: Update an Expense

```bash
curl -X PUT http://localhost:8080/api/expenses/1 \
  -H "Content-Type: application/json" \
  -d '{"description":"Updated lunch","amount":20.00,"category":{"id":1}}'
```

### Example 5: Delete an Expense

```bash
curl -X DELETE http://localhost:8080/api/expenses/1
```

## Testing the API

You can test the API using:
- **cURL** - Command line tool (examples provided above)
- **Postman** - Import the endpoints and test interactively
- **HTTPie** - User-friendly command line HTTP client
- **Browser** - For GET requests only

## Notes

- All timestamps are in ISO 8601 format (LocalDateTime)
- Category names must be unique
- Deleting a category cascades to all associated expenses
- Amounts are stored as Double values
- The database is automatically created and initialized on first run
