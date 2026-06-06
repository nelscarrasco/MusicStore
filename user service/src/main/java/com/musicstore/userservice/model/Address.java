package com.musicstore.userservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "addresses")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String street;

    @Column(nullable = false, length = 80)
    private String city;

    @Column(nullable = false, length = 80)
    private String region;

    @Column(length = 10)
    private String zipCode;

    @Column(nullable = false, length = 50)
    private String country = "Chile";

    public Address() {}

    public Address(String street, String city, String region,
                   String zipCode, String country) {
        this.street  = street;
        this.city    = city;
        this.region  = region;
        this.zipCode = zipCode;
        this.country = country;
    }

    public Long getId()        { return id; }
    public String getStreet()  { return street; }
    public String getCity()    { return city; }
    public String getRegion()  { return region; }
    public String getZipCode() { return zipCode; }
    public String getCountry() { return country; }

    public void setId(Long id)             { this.id = id; }
    public void setStreet(String street)   { this.street = street; }
    public void setCity(String city)       { this.city = city; }
    public void setRegion(String region)   { this.region = region; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }
    public void setCountry(String country) { this.country = country; }
}
