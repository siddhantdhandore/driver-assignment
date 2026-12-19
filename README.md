# Driver Assignment System

A Java and Spring Boot application solving the **Driver Assignment** problem for a restaurant delivery system. The project supports **two execution modes** built on top of a shared, decoupled scheduling engine:

1. **Spring Boot REST API** with relational database persistence (`AssignmentBatch` & `CustomerOrder`).
2. **Console / CLI Application** reading standard input or file redirection (`input.txt`).

---

## Problem Overview

- **N** customers place orders at arrival time O, each requiring T minutes for delivery.
- **M** drivers (`D1` to `DM`) are available; each driver can carry one order at a time.
- Each incoming order is assigned to the **lowest-numbered driver who is free** at the time the order is placed (`arrivalTime >= driverAvailableAt`).
- If all drivers are busy when an order arrives, the customer receives `No Food :-(` (`AssignmentStatus.NO_DRIVER_AVAILABLE`).

---

## Tech Stack

- **Language:** Java 17+
- **Framework:** Spring Boot (Spring Web, Spring Data JPA, Jakarta Bean Validation)
- **Database:** H2 / MySQL (configured via `application.properties`)
- **Utilities:** Lombok, Maven
- **Testing:** JUnit 5

---

## Project Structure

```text
driver-assignment/
├── input.txt                                          # Sample console input
├── pom.xml                                            # Maven dependencies & build config
└── src/
    ├── main/
    │   ├── java/org/example/
    │   │   ├── ConsoleApplication.java                # Entry point for CLI mode
    │   │   ├── SpringApplication.java                 # Entry point for Spring Boot REST API
    │   │   ├── console/
    │   │   │   ├── ArrayOrderInput.java               # Adapter for 2D array console input
    │   │   │   └── ConsoleHelper.java                 # Input parsing & console formatting
    │   │   ├── service/
    │   │   │   ├── OrderAssignmentService.java        # Core driver assignment algorithm
    │   │   │   ├── OrderInput.java                    # Input source abstraction
    │   │   │   ├── AssignmentResult.java              # Per-order assignment result
    │   │   │   └── AssignmentStatus.java              # ASSIGNED | NO_DRIVER_AVAILABLE
    │   │   └── web/
    │   │       ├── config/AppConfig.java              # Spring bean configuration
    │   │       ├── controller/
    │   │       │   └── DriverAssignmentController.java
    │   │       ├── dto/                               # Request/Response records & validation
    │   │       ├── exception/
    │   │       │   ├── AssignmentNotFoundException.java
    │   │       │   └── GlobalExceptionHandler.java
    │   │       ├── model/
    │   │       │   ├── AssignmentBatch.java           # Parent entity (UUID batch_id)
    │   │       │   ├── CustomerOrder.java             # Child entity (@ManyToOne)
    │   │       │   └── ListOrderInput.java            # Adapter for REST DTO list
    │   │       ├── repository/
    │   │       │   └── AssignmentBatchRepository.java
    │   │       └── service/
    │   │           └── AssignmentApplicationService.java
    │   └── resources/
    │       └── application.properties                 # Server & datasource properties
    └── test/
        └── java/org/example/service/
            └── OrderAssignmentServiceTest.java        # Unit tests for scheduling logic
```

---

## Database Design

The persistence layer uses a normalized two-table relational schema:

1. **`assignment_batches`**
    - `batch_id` (`CHAR(36)`, Primary Key): Unique UUID identifying the batch request.
    - `number_of_drivers` (`INT`, Not Null): Total drivers available for the batch.
    - `number_of_customers` (`INT`, Not Null): Total customer orders in the batch.
2. **`customer_orders`**
    - `id` (`BIGINT`, Auto-Increment Primary Key)
    - `batch_id` (`CHAR(36)`, Foreign Key → `assignment_batches.batch_id`)
    - `customer_number` (`INT`, Not Null): 1-based customer index within the batch (unique per `batch_id`).
    - `arrival_time` (`INT`, Not Null)
    - `delivery_time` (`INT`, Not Null)
    - `driver_number` (`INT`, Nullable): Assigned driver index (`1..M`), or `NULL` if unassigned.
    - `assignment_status` (`VARCHAR`, Enum): `ASSIGNED` or `NO_DRIVER_AVAILABLE`.

The application creates its tables automatically (Hibernate). **The scripts in sql/ are optional and are not run by the application.** They contain the equivalent schema, sample data and example queries, to be run manually against an empty H2 or MySQL database.

---

## How to Run

### 1. Run as a Spring Boot REST API

```bash
# Clone the repository
git clone -b webImplementation https://github.com/siddhantdhandore/driver-assignment


# Start the Spring Boot server
./mvnw spring-boot:run
```
*(Or run `org.example.SpringApp` directly from IntelliJ IDEA.)*

**(Please enable Lombok Annotation Processing, if running via IntelliJ or other IDE.)**

### 2. Run as a Console Application

You can run `org.example.ConsoleApp` from your IDE or via Maven/Java using the included `input.txt`:

**Sample `input.txt`:**
```text
6,2
1,10
4,20
15,5
22,20
24,10
25,10
```

**Sample Console Output:**
```text
C1 - D1
C2 - D2
C3 - D1
C4 - D1
C5 - D2
C6 - No Food :-(
```

Compile and run from the project root (adjust the source path to your layout):

```bash
javac -d out -sourcepath src/main/java src/main/java/org/example/ConsoleApplication.java
Get-Content input.txt | java -cp out org.example.ConsoleApp
```

Or run `Application` from your IDE and type the input into the console.

### 3. Run Unit Tests

```bash
./mvnw test
```

---

## REST API Reference


BASE_URL - http://localhost:8080/api/assignments

### 1. Create Assignment Batch
- **Endpoint:** `POST /api/assignments` *(adjust path if mapped to `/assignments` in `DriverAssignmentController`)*
- **Request Body:**
```json
{
  "numberOfDrivers": 2,
  "numberOfCustomers": 6,
  "orders": [
    { "arrivalTime": 1, "deliveryTime": 10 },
    { "arrivalTime": 4, "deliveryTime": 20 },
    { "arrivalTime": 15, "deliveryTime": 5 },
    { "arrivalTime": 22, "deliveryTime": 20 },
    { "arrivalTime": 24, "deliveryTime": 10 },
    { "arrivalTime": 25, "deliveryTime": 10 }
  ]
}
```
- **Response (`200 OK` / `201 Created`):**
```json
{
  "batchId": "82d8fd92-b7ff-4faf-bb5b-5e4f9dc505c0",
  "numberOfDrivers": 2,
  "numberOfCustomers": 6,
  "orders": [
    { "customerNumber": "C1", "assignment": "D1", "arrivalTime": 1, "deliveryTime": 10, "assignmentStatus": "ASSIGNED" },
    { "customerNumber": "C2", "assignment": "D2", "arrivalTime": 4, "deliveryTime": 20, "assignmentStatus": "ASSIGNED" },
    { "customerNumber": "C3", "assignment": "D1", "arrivalTime": 15, "deliveryTime": 5, "assignmentStatus": "ASSIGNED" },
    { "customerNumber": "C4", "assignment": "D1", "arrivalTime": 22, "deliveryTime": 20, "assignmentStatus": "ASSIGNED" },
    { "customerNumber": "C5", "assignment": "D2", "arrivalTime": 24, "deliveryTime": 10, "assignmentStatus": "ASSIGNED" },
    { "customerNumber": "C6", "assignment": "No Food :-(", "arrivalTime": 25, "deliveryTime": 10, "assignmentStatus": "NO_DRIVER_AVAILABLE" }
  ]
}
```

### 2. Get All Assignment Batches
- **Endpoint:** `GET /api/assignments`
- **Response:** Returns all persisted batches and their associated customer orders.

### 3. Get Assignment Batch by ID
- **Endpoint:** `GET /api/assignments/{batchId}`
- **Response:** Returns the batch matching `batchId`, or `404 Not Found` if missing.

---

## Algorithm & Complexity

1. Maintain an array `driverAvailability` of size $M$ (initialized to `0`) storing the timestamp when each driver becomes free.
2. For each order in arrival order:
    - Scan drivers from `0` (`D1`) to `M - 1` (`DM`).
    - Assign the first driver where `arrivalTime >= driverAvailability[i]` and update `driverAvailability[i] = arrivalTime + deliveryTime`.
    - If no driver is available, mark the order `NO_DRIVER_AVAILABLE`.

- **Time Complexity:** $\mathcal{O}(N \times M)$ per batch.
- **Space Complexity:** $\mathcal{O}(M)$ for driver availability tracking and $\mathcal{O}(N)$ for assignment results.
