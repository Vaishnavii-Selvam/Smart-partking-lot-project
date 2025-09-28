package com.parkinglot.dto;

import com.parkinglot.model.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

public class VehicleRequest {

    @NotBlank
    @Setter
    @Getter
    private String licensePlate;

    @NotNull
    @Setter
    @Getter
    private VehicleType vehicleType;

    @Setter
    @Getter
    private String make;

    @Setter
    @Getter
    private String model;
}
