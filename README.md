# Spring Boot Transactional Management (ACID Principles)

## Project Overview
This project illustrates the power of the **`@Transactional`** annotation. In modern applications, business processes often involve updating multiple tables. If a process crashes halfway through, you end up with "garbage data" (e.g., an Employee exists but has no Address). This project shows how Spring prevents that by rolling back the entire operation if an error occurs.



---

##  Technical Concepts

### 1. Declarative Transaction Management
We use `@EnableTransactionManagement` in the main class and `@Transactional` in the service layer. Spring creates a **Proxy** around the `addEmployee` method.
* **Commit**: If the method completes successfully, Spring tells the database to save all changes permanently.
* **Rollback**: If a `RuntimeException` (or any exception specified in `rollbackOn`) is thrown, Spring tells the database to undo everything that happened inside that method.



### 2. Entity Relationships (`@OneToOne`)
We define a one-to-one relationship between `Employee` and `Address`.
* **Employee**: The parent entity stored in `emp_info`.
* **Address**: The child entity stored in `add_info`, which holds a foreign key to the Employee.

### 3. Spring Data JPA Repositories
By extending `JpaRepository`, we gain instant access to CRUD operations. The `save()` method is used here to demonstrate how multiple saves interact within a single transaction boundary.

---

## Component Reference

### `EmployeeService.java` (The Logic)
This is the heart of the project. It uses `@Transactional(rollbackOn = Exception.class)`.
> **Note on the Bug:** The code provided intentionally contains a `NullPointerException` (assigning `Address address = null` then calling `address.setId()`). This is a **perfect test case** to prove that the `Employee` record will NOT be saved to the database even though `employeeRepository.save(employee)` was called before the crash.

### `AddressService.java`
A supporting service that demonstrates how transactions can propagate across different service beans.

### `application.properties`
Configures the connection to a MySQL database on Aiven Cloud and sets `hibernate.ddl-auto=update` to automatically create the `emp_info` and `add_info` tables.

---

##  Execution & Testing Flow

1. **The Request**: A JSON payload for a new Employee is sent to `/api/employee/add`.
2. **Step 1 (Success)**: `employeeRepository.save(employee)` is called. The employee is "staged" in the database.
3. **Step 2 (Failure)**: The code hits `address.setId()` while `address` is null. A `NullPointerException` is thrown.
4. **The Rollback**: Spring detects the exception, realizes the transaction is incomplete, and triggers a **Rollback**.
5. **The Result**: Check your MySQL database—no new row exists in `emp_info`. The data remains consistent.



---

##  How to Test

1. **Setup**: Update the `spring.datasource.password` in `application.properties`.
2. **Build**: Run `mvn clean install`.
3. **Run**: Start the application using `SpringBootTransactionalManagementApplication.java`.
4. **Trigger**: Use Postman to send a POST request:
    - **URL**: `http://localhost:8080/api/employee/add`
    - **Body (JSON)**: `{"name": "John Doe"}`
5. **Verify**: You will receive a "Transaction failed" error message. Query your database; you will see that "John Doe" was **not** added, proving the rollback worked.