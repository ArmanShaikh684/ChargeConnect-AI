package com.chargeconnect.vehicle.service;

import org.springframework.stereotype.Service;

import com.chargeconnect.vehicle.repository.VehicleRepository;
import com.chargeconnect.vehicle.entity.Vehicle;
import com.chargeconnect.vehicle.dto.VehicleRequest;
import com.chargeconnect.vehicle.dto.VehicleResponse;

import com.chargeconnect.user.entity.User;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }
}