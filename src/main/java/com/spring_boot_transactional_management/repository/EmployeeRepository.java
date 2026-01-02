// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.spring_boot_transactional_management.repository".
package com.spring_boot_transactional_management.repository;

// Importing the Employee entity class.
// This represents the "emp_info" table in the database.
import com.spring_boot_transactional_management.model.Employee;

// Importing Spring Data JPA's JpaRepository.
// JpaRepository is a special interface that provides built-in methods
// for performing database operations (like save, find, delete).
import org.springframework.data.jpa.repository.JpaRepository;

// This interface is called EmployeeRepository.
// It extends JpaRepository, which means it inherits all the ready-made methods
// to interact with the Employee table in the database.
//
// JpaRepository<Employee, Integer> means:
// - Employee → the entity class this repository works with.
// - Integer → the type of the primary key (ID) in the Employee table.
//
// Because of this, we don’t need to write SQL queries manually.
// Spring Data JPA will automatically generate them for us.
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    // No extra code is needed here.
    // We already get methods like:
    // - save(Employee e) → to insert or update an employee.
    // - findById(Integer id) → to find an employee by ID.
    // - findAll() → to get all employees.
    // - deleteById(Integer id) → to delete an employee by ID.
}