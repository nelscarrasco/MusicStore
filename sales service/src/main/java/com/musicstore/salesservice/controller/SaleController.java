package com.musicstore.salesservice.controller;

import com.musicstore.salesservice.dto.SaleRequest;
import com.musicstore.salesservice.model.Sale;
import com.musicstore.salesservice.model.SaleDetail;
import com.musicstore.salesservice.service.SaleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    // GET /api/sales
    @GetMapping
    public ResponseEntity<List<Sale>> findAll() {
        return ResponseEntity.ok(saleService.findAll());
    }

    // GET /api/sales/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Sale> findById(@PathVariable Long id) {
        return saleService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/sales/customer/{customerId}
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Sale>> findByCustomer(
            @PathVariable Long customerId) {
        return ResponseEntity.ok(saleService.findByCustomer(customerId));
    }

    // GET /api/sales/status/{status}
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Sale>> findByStatus(
            @PathVariable String status) {
        return ResponseEntity.ok(saleService.findByStatus(status));
    }

    // GET /api/sales/{id}/details
    @GetMapping("/{id}/details")
    public ResponseEntity<List<SaleDetail>> findDetails(
            @PathVariable Long id) {
        return ResponseEntity.ok(saleService.findDetails(id));
    }

    // POST /api/sales
    // Body: { "customerId": 1, "employeeId": 1, "paymentMethod": "TARJETA", "details": [...] }
    @PostMapping
    public ResponseEntity<Sale> save(@RequestBody SaleRequest request) {
        Sale sale = new Sale(
                request.getCustomerId(),
                request.getEmployeeId(),
                request.getPaymentMethod()
        );

        List<SaleDetail> details = new ArrayList<>();
        for (var d : request.getDetails()) {
            SaleDetail detail = new SaleDetail();
            detail.setProductId(d.getProductId());
            detail.setQuantity(d.getQuantity());
            details.add(detail);
        }

        Sale saved = saleService.save(sale, details);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/sales/{id}/cancel
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Sale> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(saleService.cancel(id));
    }
}
