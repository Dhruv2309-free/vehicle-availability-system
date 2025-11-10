package com.example.vehicleapp.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "vehicle")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String vin;

    private String make;
    private String model;
    private Integer year;
    private String color;
    private Integer mileage;
    private Double price;

    @ManyToOne
    @JoinColumn(name = "dealership_id")
    private Dealership dealership;

    private Instant createdAt = Instant.now();

    public Vehicle() {}

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getVin() { return vin; }
    public void setVin(String vin) { this.vin = vin; }
    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public Integer getMileage() { return mileage; }
    public void setMileage(Integer mileage) { this.mileage = mileage; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Dealership getDealership() { return dealership; }
    public void setDealership(Dealership dealership) { this.dealership = dealership; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
