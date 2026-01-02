// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.spring_boot_transactional_management.service".
package com.spring_boot_transactional_management.service;

// Importing the Address entity class (represents the "add_info" table).
import com.spring_boot_transactional_management.model.Address;

// Importing the Employee entity class (represents the "emp_info" table).
import com.spring_boot_transactional_management.model.Employee;

// Importing the EmployeeRepository interface.
// This is used to perform database operations (like save, find, delete) on the Employee table.
import com.spring_boot_transactional_management.repository.EmployeeRepository;

// Importing transactional annotation.
// @Transactional is used to ensure that multiple database operations happen together as one unit.
// If something goes wrong, all operations are rolled back (undone).
import jakarta.transaction.Transactional;

// Importing Spring annotations.
import org.springframework.beans.factory.annotation.Autowired; // Used to automatically inject dependencies.
import org.springframework.stereotype.Service;                // Marks this class as a Service in Spring.

// @Service tells Spring:
// "This class contains business logic and should be managed as a Service bean."
// Service classes sit between the Controller (handling requests) and Repository (talking to the database).
@Service
public class EmployeeService {

    // @Autowired tells Spring:
    // "Automatically inject the EmployeeRepository bean here."
    // This means we don’t need to manually create an EmployeeRepository object.
    @Autowired
    private EmployeeRepository employeeRepository;

    // @Autowired tells Spring:
    // "Automatically inject the AddressService bean here."
    // This allows us to call methods from AddressService to save addresses.
    @Autowired
    private AddressService addressService;

    // @Transactional(rollbackOn = Exception.class) means:
    // - This method runs inside a transaction.
    // - If any exception occurs, ALL database changes made in this method will be rolled back (undone).
    // This ensures data consistency.
    @Transactional(rollbackOn = Exception.class)
    public Employee addEmployee(Employee employee) throws Exception {

        // Save the employee to the database.
        // employeeRepository.save(employee) inserts a new row into the "emp_info" table.
        Employee employeeSavedToDB = this.employeeRepository.save(employee);

        // ❌ PROBLEM: Address is set to null here.
        // This will cause a NullPointerException when we try to call address.setId().
        // Correct approach: create a new Address object using "new Address()".
        // Example:
        // Address address = new Address();

        // Create address for employee (currently incorrect because address = null).
        Address address = null; // <-- This is wrong. Should be: new Address().
        address.setId(123L); // Trying to set ID (will crash because address is null).
        address.setAddress("Varanasi"); // Set address string.
        address.setEmployee(employee); // Link this address to the employee.

        // Optional rollback test (commented out):
        // If the employee name is "error", throw an exception to force rollback.
        // This is useful for testing transactional behavior.
        // if(employee.getName().equalsIgnoreCase("error")) {
        //     throw new RuntimeException("Simulated Exception: Forcing rollback!");
        // }

        // Save the address to the database using AddressService.
        this.addressService.addAddress(address);

        // Return the saved employee object.
        return employeeSavedToDB;
    }
}