package com.parkinglot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

@Entity
public class Vehicle {

    @Id
    @lombok.Setter
    @lombok.Getter
    private String licensePlate;

    @Enumerated(EnumType.STRING)
    @lombok.Setter
    @lombok.Getter
    private VehicleType vehicleType;

    @lombok.Setter
    @lombok.Getter
    private String make;
    @lombok.Setter
    @lombok.Getter
    private String model;

    public Vehicle() {}

    public Vehicle(String licensePlate, VehicleType vehicleType, String make, String model) {
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
        this.make = make;
        this.model = model;
    }

}
