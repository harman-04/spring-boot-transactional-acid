// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.spring_boot_transactional_management.controller".
package com.spring_boot_transactional_management.controller;

// Importing the Employee entity class.
// This represents the "emp_info" table in the database.
import com.spring_boot_transactional_management.model.Employee;

// Importing the EmployeeService class.
// This contains the business logic for saving employees and handling transactions.
import com.spring_boot_transactional_management.service.EmployeeService;

// Importing Spring annotations and classes for building REST APIs.
import org.springframework.beans.factory.annotation.Autowired;   // Used to automatically inject dependencies.
import org.springframework.http.ResponseEntity;                 // Represents the full HTTP response (status + body).
import org.springframework.web.bind.annotation.PostMapping;     // Maps HTTP POST requests to a method.
import org.springframework.web.bind.annotation.RequestBody;     // Binds the request JSON body to a Java object.
import org.springframework.web.bind.annotation.RequestMapping;  // Maps a base URL to this controller.
import org.springframework.web.bind.annotation.RestController;  // Marks this class as a REST controller.

// @RestController tells Spring:
// "This class will handle REST API requests and return responses directly (usually JSON or text)."
@RestController

// @RequestMapping("/api/employee") means:
// All URLs handled by this controller will start with "/api/employee".
// Example: http://localhost:8080/api/employee/add
@RequestMapping("/api/employee")
public class EmployeeController {

    // @Autowired tells Spring:
    // "Automatically inject the EmployeeService bean here."
    // This allows us to call methods from EmployeeService without manually creating an object.
    @Autowired
    private EmployeeService employeeService;

    // @PostMapping("/add") means:
    // This method will run when the user sends a POST request to "/api/employee/add".
    // Example: POST http://localhost:8080/api/employee/add
    @PostMapping("/add")
    public ResponseEntity<?> saveEmployee(@RequestBody Employee employee) {
        try {
            // Call the service layer to save the employee.
            // This may also save the employee’s address (depending on EmployeeService logic).
            Employee employeeSaved = employeeService.addEmployee(employee);

            // If everything works fine, return HTTP 200 (OK) with the saved employee object.
            return ResponseEntity.ok(employeeSaved);
        } catch (Exception e) {
            // If something goes wrong (like a database error or transaction rollback),
            // return HTTP 400 (Bad Request) with an error message.
            return ResponseEntity.badRequest().body("Transaction failed: " + e.getMessage());
        }
    }
}