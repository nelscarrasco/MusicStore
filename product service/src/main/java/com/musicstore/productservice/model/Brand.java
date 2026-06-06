package com.musicstore.productservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "brands")
public class Brand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String name;

    @Column(length = 60)
    private String countryOrigin;

    public Brand() {}

    public Brand(String name, String countryOrigin) {
        this.name = name;
        this.countryOrigin = countryOrigin;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getCountryOrigin() { return countryOrigin; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCountryOrigin(String countryOrigin) { this.countryOrigin = countryOrigin; }
}
