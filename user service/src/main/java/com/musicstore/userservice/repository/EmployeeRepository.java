package com.musicstore.userservice.repository;

import com.musicstore.userservice.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByAuthUserId(Long authUserId);
    boolean existsByRut(String rut);
}
