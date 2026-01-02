// This line defines the "package" where this file belongs.
package com.spring_boot_transactional_management.repository;

// Importing the Address entity class.
// This represents the "add_info" table in the database.
import com.spring_boot_transactional_management.model.Address;

// Importing Spring Data JPA's JpaRepository.
import org.springframework.data.jpa.repository.JpaRepository;

// This interface is called AddressRepository.
// It extends JpaRepository, which means it inherits all the ready-made methods
// to interact with the Address table in the database.
//
// JpaRepository<Address, Long> means:
// - Address → the entity class this repository works with.
// - Long → the type of the primary key (ID) in the Address table.
//
// Just like EmployeeRepository, we don’t need to write SQL queries manually.
// Spring Data JPA will generate them automatically.
public interface AddressRepository extends JpaRepository<Address,Long> {
    // No extra code is needed here.
    // We already get methods like:
    // - save(Address a) → to insert or update an address.
    // - findById(Long id) → to find an address by ID.
    // - findAll() → to get all addresses.
    // - deleteById(Long id) → to delete an address by ID.
}