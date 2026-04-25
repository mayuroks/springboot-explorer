# Spring Boot API Exercises - Build Your Hands-On Experience

Setup: Create new Spring Boot project, add web dependency, build @RestController endpoints for each exercise.

Models needed (create first):
```
User: id, name, email, age
Product: id, name, price, stock
Order: id, userId, productId, quantity, total
Address: street, city, state, zipcode
FileMetadata: filename, size, uploadDate
```

---

## 1. GET - Basic Variations (5 exercises)

### Ex 1.1: Simple String Response
**Path:** `GET /api/hello`
**Returns:** Plain text "Hello from Spring Boot!"
**Status:** 200 OK
**Note:** Use `@GetMapping` + return String

---

### Ex 1.2: Get Single Object as JSON
**Path:** `GET /api/user/1`
**Returns:** JSON User object: `{id: 1, name: "John", email: "john@test.com", age: 30}`
**Status:** 200 OK
**Note:** Return User POJO, Spring auto-converts to JSON

---

### Ex 1.3: Get List of Objects
**Path:** `GET /api/users`
**Returns:** JSON array of users: `[{...}, {...}]`
**Status:** 200 OK
**Note:** Create mock list in-memory, return `List<User>`

---

### Ex 1.4: Path Variable + Query Parameters
**Path:** `GET /api/users/{id}?details=full`
**Returns:** Single User if `details=full`, else minimal `{id, name}`
**Status:** 200 OK
**Note:** Use `@PathVariable` for id, `@RequestParam` for details

---

### Ex 1.5: Not Found Scenario
**Path:** `GET /api/user/999` (non-existent)
**Returns:** 404 Not Found + custom message `{"error": "User not found"}`
**Status:** 404 NOT_FOUND
**Note:** Check if exists, return `ResponseEntity.notFound().build()` or `ResponseEntity.status(404).body(...)`

---

## 2. POST - Create Operations (5 exercises)

### Ex 2.1: Simple String Request/Response
**Path:** `POST /api/echo`
**Request Body:** `{"message": "Hello"}`
**Returns:** `{"echoed": "Hello", "timestamp": "2026-04-22T10:00:00"}`
**Status:** 201 Created
**Note:** Use `@PostMapping` + `@RequestBody`

---

### Ex 2.2: Create Single Object
**Path:** `POST /api/users`
**Request:** `{name: "Alice", email: "alice@test.com", age: 25}`
**Returns:** Created User with generated `id: 1`
**Status:** 201 Created
**Note:** Assign next ID, store in list, return created object with `ResponseEntity.status(201).body(user)` or `ResponseEntity.created(...)`

---

### Ex 2.3: Nested Object Creation
**Path:** `POST /api/user-with-address`
**Request:** `{user: {name: "Bob", email: "bob@test.com"}, address: {street: "123 Main", city: "NYC"}}`
**Returns:** `{id: 2, name: "Bob", address: {...}}`
**Status:** 201 Created
**Note:** Create custom class `UserWithAddress` for request mapping

---

### Ex 2.4: Create from List Input
**Path:** `POST /api/order`
**Request:** `{userId: 1, items: [{productId: 10, qty: 2}, {productId: 20, qty: 1}]}`
**Returns:** New Order `{id: 101, userId: 1, total: 550.00}`
**Status:** 201 Created
**Note:** Calculate total from items, generate order ID

---

### Ex 2.5: Validation + Error Response
**Path:** `POST /api/user` with missing email
**Request:** `{name: "Charlie"}` (missing email)
**Returns:** 400 Bad Request + `{"error": "Email required", "field": "email"}`
**Status:** 400 BAD_REQUEST
**Note:** Add validation logic before creating, return error if invalid

---

## 3. PUT - Update Operations (4 exercises)

### Ex 3.1: Full Object Update
**Path:** `PUT /api/user/1`
**Request:** `{name: "John Updated", email: "john.new@test.com", age: 31}`
**Returns:** Updated User object
**Status:** 200 OK
**Note:** Find user by ID, replace all fields, return updated

---

### Ex 3.2: Partial Update (PATCH-like)
**Path:** `PUT /api/user/1/email`
**Request:** `{email: "newemail@test.com"}`
**Returns:** `{id: 1, email: "newemail@test.com"}`
**Status:** 200 OK
**Note:** Only update provided field(s)

---

### Ex 3.3: Upsert (Update or Create)
**Path:** `PUT /api/user/999`
**Request:** `{name: "New User", email: "new@test.com", age: 28}`
**Returns:** New User with `id: 999` (created) OR updated existing
**Status:** 200 OK (update) or 201 Created (new)
**Note:** Check if exists - update if yes, create if no

---

### Ex 3.4: Batch Update
**Path:** `PUT /api/users/status`
**Request:** `{ids: [1,2,3], status: "active"}`
**Returns:** `{updated: 3, users: [{...}, {...}, {...}]}`
**Status:** 200 OK
**Note:** Update multiple users at once

---

## 4. DELETE - Remove Operations (3 exercises)

### Ex 4.1: Delete with No Content Response
**Path:** `DELETE /api/user/1`
**Returns:** Empty response
**Status:** 204 No Content
**Note:** Remove from list, return `ResponseEntity.noContent().build()`

---

### Ex 4.2: Delete with Response Body
**Path:** `DELETE /api/user/1`
**Returns:** `{deleted: true, id: 1, message: "User deleted successfully"}`
**Status:** 200 OK
**Note:** Remove from list, return confirmation object

---

### Ex 4.3: Delete Not Found
**Path:** `DELETE /api/user/999` (non-existent)
**Returns:** 404 Not Found + `{"error": "User not found, cannot delete"}`
**Status:** 404 NOT_FOUND
**Note:** Check if exists first, return 404 if not

---

## 5. File Operations (3 exercises)

### Ex 5.1: Upload Single File
**Path:** `POST /api/upload`
**Request:** Multipart form-data with file field
**Returns:** `{filename: "document.pdf", size: 204800, uploadDate: "2026-04-22"}`
**Status:** 201 Created
**Note:** Use `@RequestParam("file") MultipartFile file`, save/store, return metadata

---

### Ex 5.2: Upload Multiple Files
**Path:** `POST /api/upload-batch`
**Request:** Multipart with multiple files
**Returns:** `{count: 3, files: [{filename: "...", size: ...}, ...]}`
**Status:** 201 Created
**Note:** Use `@RequestParam("files") List<MultipartFile> files`

---

### Ex 5.3: Download File
**Path:** `GET /api/download/{filename}`
**Returns:** File as byte stream
**Status:** 200 OK
**Note:** Return `ResponseEntity<byte[]>` with `Content-Disposition` header

---

## 6. Complex Responses (3 exercises)

### Ex 6.1: Nested Objects (User with Orders)
**Path:** `GET /api/user/1/full`
**Returns:** `{id: 1, name: "John", email: "...", orders: [{id: 101, total: 500}, {id: 102, total: 250}]}`
**Status:** 200 OK
**Note:** Create custom response class with nested List<Order>

---

### Ex 6.2: Paginated Response
**Path:** `GET /api/users?page=1&size=10`
**Returns:** `{data: [...], currentPage: 1, totalPages: 5, totalRecords: 50}`
**Status:** 200 OK
**Note:** Create `Page<User>` wrapper, implement pagination logic

---

### Ex 6.3: Custom Success/Error Envelope
**Path:** `GET /api/user/1`
**Returns (success):** `{success: true, data: {id: 1, ...}, message: null}`
**Returns (error):** `{success: false, data: null, message: "User not found"}`
**Status:** 200 or 404
**Note:** Create wrapper `ApiResponse<T>` for consistency

---

## 7. Error Handling Scenarios (3 exercises)

### Ex 7.1: Validation Error with Field Details
**Path:** `POST /api/user`
**Request:** `{name: ""}` (empty), `age: -5` (invalid)
**Returns:** `{errors: [{field: "name", message: "Required"}, {field: "age", message: "Must be > 0"}]}`
**Status:** 400 BAD_REQUEST
**Note:** Validate multiple fields, return all errors together

---

### Ex 7.2: Server Error Handling
**Path:** `GET /api/users` (simulate error in service)
**Request:** Normal
**Returns:** `{error: "Internal server error", code: "ERR_500"}`
**Status:** 500 INTERNAL_SERVER_ERROR
**Note:** Catch exception, log it, return generic error message

---

### Ex 7.3: Conflict/Duplicate Error
**Path:** `POST /api/user` with duplicate email
**Request:** `{name: "Bob", email: "john@test.com"}` (email exists)
**Returns:** `{error: "Email already exists", code: "DUPLICATE_EMAIL"}`
**Status:** 409 CONFLICT
**Note:** Check uniqueness before creating, return 409 if duplicate

---

## Testing Commands

Use `curl` or Postman:

```bash
# Ex 1.1
curl http://localhost:8080/api/hello

# Ex 1.2
curl http://localhost:8080/api/user/1

# Ex 1.3
curl http://localhost:8080/api/users

# Ex 2.1
curl -X POST http://localhost:8080/api/echo \
  -H "Content-Type: application/json" \
  -d '{"message":"Hello"}'

# Ex 2.2
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice","email":"alice@test.com","age":25}'

# Ex 3.1
curl -X PUT http://localhost:8080/api/user/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Updated","email":"new@test.com","age":31}'

# Ex 4.1
curl -X DELETE http://localhost:8080/api/user/1

# Ex 5.1
curl -X POST http://localhost:8080/api/upload \
  -F "file=@/path/to/file.pdf"

# Ex 6.2
curl http://localhost:8080/api/users?page=1&size=10
```

---

## Progression Order

Start with: 1.1 → 1.2 → 1.3 → 2.1 → 2.2 → 3.1 → 4.1

Then tackle: 1.4, 1.5, 2.3-2.5, 3.2-3.4, 4.2-4.3

Finally: 5.x, 6.x, 7.x (harder concepts)

---

## Key Concepts to Master

- **@GetMapping, @PostMapping, @PutMapping, @DeleteMapping** - Routing
- **@RequestBody** - Parse JSON request
- **@PathVariable** - Extract from URL
- **@RequestParam** - Query parameters
- **@RequestPart** - File uploads
- **ResponseEntity** - Control HTTP status + body
- **HttpStatus** - Enum for response codes
- **@ExceptionHandler** - Global error handling
- **List, Map** - In-memory storage (mock DB)

Build these progressively. Each strengthens muscle memory for real applications.
