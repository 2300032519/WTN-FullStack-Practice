# Day 01 - Spring REST API Fundamentals

**Concepts:** Spring REST, HTTP methods, REST architecture.

## What this project does
A Spring Boot Student Management REST API with CRUD operations. Data is stored
in memory (a list), so it resets when the app restarts. Day 2 moves it to MySQL.

## Tech
Java 17, Spring Boot 3.5.0, Maven, spring-boot-starter-web

## Run
```bash
mvn spring-boot:run
```
App starts on http://localhost:8080

## Endpoints
| Method | URL | Description | Success | Error |
|---|---|---|---|---|
| GET | /students | List all students | 200 | - |
| GET | /students/{id} | Get one student | 200 | 404 |
| POST | /students | Create student (id auto-generated) | 201 | - |
| PUT | /students/{id} | Update student | 200 | 404 |
| DELETE | /students/{id} | Delete student | 204 | 404 |

Sample request body (POST / PUT):
```json
{ "studentName": "Himasri", "department": "CSE", "email": "himasri@example.com", "marks": 95.5 }
```

## Testing
Import `postman/Day01-Student-API.postman_collection.json` into Postman and run
each request. Screenshots are in `screenshots/`.

## Key concepts
- `@RestController` = `@Controller` + `@ResponseBody`: return values become JSON.
- `@RequestMapping("/students")` sets the base path for the controller.
- `@GetMapping / @PostMapping / @PutMapping / @DeleteMapping` map HTTP methods.
- `@PathVariable` reads `{id}` from the URL; `@RequestBody` converts JSON to a `Student` object (Jackson).
- `ResponseEntity` lets us control the HTTP status code (201, 204, 404).
- REST is stateless: each request carries everything the server needs.
