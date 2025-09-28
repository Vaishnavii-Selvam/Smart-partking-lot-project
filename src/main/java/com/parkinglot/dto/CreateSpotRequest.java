package com.parkinglot.dto;

import com.parkinglot.model.SpotType;
import com.parkinglot.model.VehicleType;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;

public class CreateSpotRequest {
    @NotBlank
    @Getter
    @Setter
    private String spotnumber;
    @NotNull
    @Getter
    @Setter
    private SpotType spotType;
    @NotNull
    @Getter
    @Setter
    private VehicleType supportedVehicleType;

    @NotBlank
    @Getter
    @Setter
    private String floor;

    @Getter
    @Setter
    private boolean handicapAccessible = false;


}
