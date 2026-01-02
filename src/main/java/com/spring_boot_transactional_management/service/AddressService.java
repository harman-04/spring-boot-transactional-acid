// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.spring_boot_transactional_management.service".
package com.spring_boot_transactional_management.service;

// Importing the Address entity class.
// This represents the "add_info" table in the database.
import com.spring_boot_transactional_management.model.Address;

// Importing the AddressRepository interface.
// This is used to perform database operations (like save, find, delete) on the Address table.
import com.spring_boot_transactional_management.repository.AddressRepository;

// Importing Spring annotations.
import org.springframework.beans.factory.annotation.Autowired; // Used to automatically inject dependencies.
import org.springframework.stereotype.Service;                // Marks this class as a Service in Spring.

// @Service tells Spring:
// "This class contains business logic and should be managed as a Service bean."
// Service classes sit between the Controller (handling requests) and Repository (talking to the database).
@Service
public class AddressService {

    // @Autowired tells Spring:
    // "Automatically inject the AddressRepository bean here."
    // This means we don’t need to manually create an AddressRepository object.
    @Autowired
    private AddressRepository addressRepository;

    // This method adds a new Address to the database.
    // It takes an Address object as input.
    // It calls addressRepository.save(address), which inserts the address into the "add_info" table.
    // Finally, it returns the saved Address object (including the generated ID).
    public Address addAddress(Address address) {
        return this.addressRepository.save(address);
    }
}