package com.musicstore.salesservice.repository;

import com.musicstore.salesservice.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
    List<Sale> findByCustomerId(Long customerId);
    List<Sale> findByEmployeeId(Long employeeId);
    List<Sale> findByStatus(String status);
}
