package com.chargeconnect.vehicle.entity;

import com.chargeconnect.user.entity.User;
import jakarta.persistence.*;

@Entity
@Table(name="vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    private String manufacturer;

    @Column(nullable = false,length = 100)
    private String model;

    @Column(name = "battery_capacity_kwh" , nullable = false)
    private Double batteryCapacityKwh;

    @Column(name = "range_km" , nullable = false)
    private Double rangeKm;

    @Column(name = "current_battery_percentage" , nullable = false)
    private Double currentBatteryPercentage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id" , nullable = false)
    private User user;

    public Vehicle(){
    }

    public Long getId() {
        return id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Double getBatteryCapacityKwh() {
        return batteryCapacityKwh;
    }

    public void setBatteryCapacityKwh(Double batteryCapacityKwh) {
        this.batteryCapacityKwh = batteryCapacityKwh;
    }

    public Double getRangeKm() {
        return rangeKm;
    }

    public void setRangeKm(Double rangeKm) {
        this.rangeKm = rangeKm;
    }

    public Double getCurrentBatteryPercentage() {
        return currentBatteryPercentage;
    }

    public void setCurrentBatteryPercentage(Double currentBatteryPercentage) {
        this.currentBatteryPercentage = currentBatteryPercentage;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

}
