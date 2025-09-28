package com.parkinglot.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class ParkingTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @lombok.Setter
    @lombok.Getter
    private long id;
    @lombok.Setter
    @lombok.Getter
    private String ticketNumber = UUID.randomUUID().toString();
    @lombok.Setter
    @lombok.Getter
    private String licensePlate;

    @Enumerated(EnumType.STRING)
    @lombok.Setter
    @lombok.Getter
    private VehicleType vehicleType;



    @OneToOne
    @lombok.Setter
    @lombok.Getter
    private ParkingSpot parkingSpot;
    @lombok.Setter
    @lombok.Getter
    private LocalDateTime entryTime = LocalDateTime.now();
    @lombok.Setter
    @lombok.Getter
    private LocalDateTime exitTime;
    @lombok.Setter
    @lombok.Getter
    private Double fee;

    @Enumerated(EnumType.STRING)
    @lombok.Setter
    @lombok.Getter
    private TicketStatus status = TicketStatus.ACTIVE;

    public ParkingTicket() {}

    public ParkingTicket(String licensePlate, VehicleType vehicleType, ParkingSpot parkingSpot) {
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
        this.parkingSpot = parkingSpot;
    }

    public void markExit(){
        this.exitTime = LocalDateTime.now();
        this.status = TicketStatus.COMPLETED;
    }
}
