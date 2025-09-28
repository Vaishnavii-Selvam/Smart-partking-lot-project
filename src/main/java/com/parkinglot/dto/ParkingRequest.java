package com.parkinglot.dto;

import com.parkinglot.model.VehicleType;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.NotBlank;

public class ParkingRequest {

    @lombok.Setter
    @lombok.Getter
    @NotBlank
    private String licensePlate;

    @lombok.Setter
    @lombok.Getter
    @NotNull
    private VehicleType vehicleType;

    public ParkingRequest() {}
}
