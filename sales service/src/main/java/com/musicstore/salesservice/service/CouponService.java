package com.musicstore.salesservice.service;

import com.musicstore.salesservice.model.Coupon;
import com.musicstore.salesservice.repository.CouponRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class CouponService {

    private static final Logger logger = LoggerFactory.getLogger(CouponService.class);
    private final CouponRepository couponRepository;

    public CouponService(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    public List<Coupon> findAll() {
        logger.info("Buscando todos los cupones");
        return couponRepository.findAll();
    }

    public Optional<Coupon> findById(Long id) {
        logger.info("Buscando cupon con id: {}", id);
        return couponRepository.findById(id);
    }

    public Coupon save(Coupon coupon) {
        if (couponRepository.existsByCode(coupon.getCode())) {
            throw new RuntimeException(
                    "Ya existe un cupon con el codigo: " + coupon.getCode());
        }
        logger.info("Guardando cupon: {}", coupon.getCode());
        return couponRepository.save(coupon);
    }

    public Coupon validate(String code) {
        Coupon coupon = couponRepository.findByCodeAndActiveTrue(code)
                .orElseThrow(() -> new RuntimeException(
                        "Cupon invalido o inactivo: " + code));
        if (LocalDate.now().isBefore(coupon.getValidFrom())) {
            throw new RuntimeException("El cupon aun no esta vigente");
        }
        if (LocalDate.now().isAfter(coupon.getValidUntil())) {
            throw new RuntimeException("El cupon ha expirado");
        }
        logger.info("Cupon valido: {} — {}% descuento",
                code, coupon.getDiscountPct());
        return coupon;
    }

    public void deactivate(Long id) {
        Coupon coupon = couponRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Cupon no encontrado con id: " + id));
        coupon.setActive(false);
        couponRepository.save(coupon);
        logger.info("Cupon desactivado: {}", coupon.getCode());
    }
}
