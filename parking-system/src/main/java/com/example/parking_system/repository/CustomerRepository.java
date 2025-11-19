package com.example.parking_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.parking_system.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
