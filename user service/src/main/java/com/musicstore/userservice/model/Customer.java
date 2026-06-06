package com.musicstore.userservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long authUserId;

    @Column(nullable = false, length = 80)
    private String firstName;

    @Column(nullable = false, length = 80)
    private String lastName;

    @Column(unique = true, length = 12)
    private String rut;

    @Column(length = 20)
    private String phone;

    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address address;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Customer() {}

    public Customer(Long authUserId, String firstName, String lastName,
                    String rut, String phone) {
        this.authUserId = authUserId;
        this.firstName  = firstName;
        this.lastName   = lastName;
        this.rut        = rut;
        this.phone      = phone;
    }

    public Long getId()                 { return id; }
    public Long getAuthUserId()         { return authUserId; }
    public String getFirstName()        { return firstName; }
    public String getLastName()         { return lastName; }
    public String getRut()              { return rut; }
    public String getPhone()            { return phone; }
    public Address getAddress()         { return address; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id)                  { this.id = id; }
    public void setAuthUserId(Long authUserId)  { this.authUserId = authUserId; }
    public void setFirstName(String firstName)  { this.firstName = firstName; }
    public void setLastName(String lastName)    { this.lastName = lastName; }
    public void setRut(String rut)              { this.rut = rut; }
    public void setPhone(String phone)          { this.phone = phone; }
    public void setAddress(Address address)     { this.address = address; }
    public void setCreatedAt(LocalDateTime t)   { this.createdAt = t; }
}
