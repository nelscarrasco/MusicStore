package com.musicstore.userservice.repository;

import com.musicstore.userservice.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByAuthUserId(Long authUserId);
    boolean existsByRut(String rut);
}
