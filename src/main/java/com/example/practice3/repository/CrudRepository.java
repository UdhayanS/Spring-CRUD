package com.example.practice3.repository;

import com.example.practice3.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CrudRepository extends JpaRepository<Customer, Long> {
}
