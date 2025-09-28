package com.parkinglot.dto;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

public class ParkingResponse {

    @lombok.Setter
    @lombok.Getter
    private String ticketNumber;
    @lombok.Setter
    @lombok.Getter
    private String spotNumber;
    @lombok.Setter
    @lombok.Getter
    private String floor;
    @lombok.Setter
    @lombok.Getter
    private String entryTime;

    public ParkingResponse() {}

    public ParkingResponse(String ticketNumber, String spotnumber, String floor, LocalDateTime entryTime) {
        this.ticketNumber = ticketNumber;
        this.spotNumber = spotnumber;
        this.floor = floor;
        this.entryTime = entryTime.toString();
    }
}
