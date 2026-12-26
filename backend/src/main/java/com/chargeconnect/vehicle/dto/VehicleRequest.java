package com.chargeconnect.vehicle.dto;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public class VehicleRequest {
    
    @NotBlank(message = "Manufacturer is required")
    private String manufacturer;

    @NotBlank(message = "Model is required")
    private String model;

    @NotNull(message = "Battery capacity is required")
    @Positive(message = "Battery capacity must be positive")
    private Double batteryCapacityKwh;

    @NotNull(message = "Range is required")
    @Positive(message = "Range must be positive")
    private Double rangeKm;

    @NotNull(message = "Current battery percentage is required")
    @DecimalMin(value = "0.0", message = "Battery percentage cannot be below 0")
    @DecimalMax(value = "100.0", message = "Battery percentage cannot exceed 100")
    private Double currentBatteryPercentage;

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
