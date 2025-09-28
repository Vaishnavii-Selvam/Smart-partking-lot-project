package com.parkinglot.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
public class ParkingSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @lombok.Setter
    @lombok.Getter
    private long id;

    @Column(unique = true)
    @lombok.Setter
    @lombok.Getter
    private String spotnumber;

    @Enumerated(EnumType.STRING)
    @lombok.Setter
    @lombok.Getter
    private SpotType spotType;

    @Enumerated(EnumType.STRING)
    @lombok.Setter
    @lombok.Getter
    private SpotStatus status = SpotStatus.AVAILABLE;

    @Enumerated(EnumType.STRING)
    @lombok.Setter
    @lombok.Getter
    private VehicleType supportedVehicleType;

    @lombok.Setter
    @lombok.Getter
    private String floor;
    @Getter
    @Setter
    private boolean handicapAccessible;

    @OneToOne(mappedBy = "parkingSpot")
    @Getter
    @Setter
    private ParkingTicket currentTicket;

    public ParkingSpot() {}

    public ParkingSpot(String spotnumber, SpotType spotType, VehicleType supportedVehicleType, String floor) {
        this.spotnumber = spotnumber;
        this.spotType = spotType;
        this.supportedVehicleType = supportedVehicleType;
        this.floor = floor;
    }

    public boolean canParkVehicle(VehicleType vehicleType){
        return status == SpotStatus.AVAILABLE && supportedVehicleType == vehicleType;
    }

}
