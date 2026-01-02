// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.spring_boot_transactional_management.model".
package com.spring_boot_transactional_management.model;

// Importing Jakarta Persistence (JPA) annotations.
// These are used to map Java classes to database tables.
import jakarta.persistence.*;

// Importing Lombok annotations.
// Lombok is a library that automatically generates boilerplate code like getters, setters, constructors, etc.
import lombok.*;

// @Entity tells JPA (Java Persistence API):
// "This class represents a table in the database."
// Each object of this class corresponds to one row in that table.
@Entity

// @Table(name = "emp_info") tells JPA:
// "Map this class to the database table named emp_info."
// If we didn’t specify, JPA would use the class name (Employee) as the table name by default.
@Table(name = "emp_info")

// Lombok annotations:
// @Setter → Automatically generates "set" methods for all fields (e.g., setName).
// @Getter → Automatically generates "get" methods for all fields (e.g., getName).
// @AllArgsConstructor → Generates a constructor with all fields as parameters.
// @NoArgsConstructor → Generates a constructor with no parameters (default constructor).
// @ToString → Generates a toString() method that prints all field values.
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Employee {

    // @Id tells JPA:
    // "This field is the primary key of the table."
    // A primary key uniquely identifies each row in the table.
    @Id

    // @GeneratedValue(strategy = GenerationType.IDENTITY) tells JPA:
    // "Let the database automatically generate the ID value."
    // For example, if the database uses auto-increment, the ID will increase automatically (1, 2, 3...).
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; // This field stores the unique ID of the employee.

    // This field stores the employee's name.
    // Since no annotation is used, JPA will map it directly to a column named "name" in the table.
    private String name;
}