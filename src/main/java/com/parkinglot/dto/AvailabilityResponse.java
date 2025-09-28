package com.parkinglot.dto;

import com.parkinglot.model.VehicleType;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

public class AvailabilityResponse {

    @Getter
    @Setter
    private Map<VehicleType,Integer> availableSpots;
    @Getter
    @Setter
    private int totalCapacity;

    public AvailabilityResponse(Map<VehicleType, Integer> availabilityMap, int totalCapacity) {
        this.availableSpots = availabilityMap;
        this.totalCapacity = totalCapacity;
    }
}
