package com.musicstore.salesservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "coupons")
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal discountPct;

    @Column(nullable = false)
    private LocalDate validFrom;

    @Column(nullable = false)
    private LocalDate validUntil;

    @Column(nullable = false)
    private Boolean active = true;

    public Coupon() {}

    public Coupon(String code, BigDecimal discountPct,
                  LocalDate validFrom, LocalDate validUntil) {
        this.code        = code;
        this.discountPct = discountPct;
        this.validFrom   = validFrom;
        this.validUntil  = validUntil;
    }

    public Long getId()                { return id; }
    public String getCode()            { return code; }
    public BigDecimal getDiscountPct() { return discountPct; }
    public LocalDate getValidFrom()    { return validFrom; }
    public LocalDate getValidUntil()   { return validUntil; }
    public Boolean getActive()         { return active; }

    public void setId(Long id)                      { this.id = id; }
    public void setCode(String code)                { this.code = code; }
    public void setDiscountPct(BigDecimal d)        { this.discountPct = d; }
    public void setValidFrom(LocalDate validFrom)   { this.validFrom = validFrom; }
    public void setValidUntil(LocalDate validUntil) { this.validUntil = validUntil; }
    public void setActive(Boolean active)           { this.active = active; }
}
