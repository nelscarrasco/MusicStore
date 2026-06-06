package com.musicstore.salesservice.controller;

import com.musicstore.salesservice.model.Coupon;
import com.musicstore.salesservice.service.CouponService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/coupons")
public class CouponController {

    private final CouponService couponService;

    public CouponController(CouponService couponService) {
        this.couponService = couponService;
    }

    // GET /api/coupons
    @GetMapping
    public ResponseEntity<List<Coupon>> findAll() {
        return ResponseEntity.ok(couponService.findAll());
    }

    // GET /api/coupons/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Coupon> findById(@PathVariable Long id) {
        return couponService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/coupons/validate/{code}
    @GetMapping("/validate/{code}")
    public ResponseEntity<Coupon> validate(@PathVariable String code) {
        return ResponseEntity.ok(couponService.validate(code));
    }

    // POST /api/coupons
    @PostMapping
    public ResponseEntity<Coupon> save(@RequestBody Coupon coupon) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(couponService.save(coupon));
    }

    // DELETE /api/coupons/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivate(@PathVariable Long id) {
        couponService.deactivate(id);
        return ResponseEntity.noContent().build();
    }
}
