package com.musicstore.userservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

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

    @Column(nullable = false, length = 60)
    private String position;

    @Column(nullable = false)
    private LocalDate hireDate;

    public Employee() {}

    public Employee(Long authUserId, String firstName, String lastName,
                    String rut, String position, LocalDate hireDate) {
        this.authUserId = authUserId;
        this.firstName  = firstName;
        this.lastName   = lastName;
        this.rut        = rut;
        this.position   = position;
        this.hireDate   = hireDate;
    }

    public Long getId()           { return id; }
    public Long getAuthUserId()   { return authUserId; }
    public String getFirstName()  { return firstName; }
    public String getLastName()   { return lastName; }
    public String getRut()        { return rut; }
    public String getPosition()   { return position; }
    public LocalDate getHireDate(){ return hireDate; }

    public void setId(Long id)                  { this.id = id; }
    public void setAuthUserId(Long authUserId)  { this.authUserId = authUserId; }
    public void setFirstName(String firstName)  { this.firstName = firstName; }
    public void setLastName(String lastName)    { this.lastName = lastName; }
    public void setRut(String rut)              { this.rut = rut; }
    public void setPosition(String position)    { this.position = position; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
}
