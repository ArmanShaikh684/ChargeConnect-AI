package com.chargeconnect.vehicle.dto;

public class VehicleResponse {
    
    private Long id;
    private String manufacturer;
    private String model;
    private Double batteryCapacityKwh;
    private Double rangeKm;
    private Double currentBatteryPercentage;
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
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

    
}
