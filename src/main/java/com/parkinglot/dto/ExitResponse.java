package com.parkinglot.dto;

import java.time.LocalDateTime;

public class ExitResponse {
    @lombok.Setter
    @lombok.Getter
    private String ticketNumber;
    @lombok.Setter
    @lombok.Getter
    private String licensePlate;
    @lombok.Setter
    @lombok.Getter
    private LocalDateTime entryTime;
    @lombok.Setter
    @lombok.Getter
    private LocalDateTime exitTime;
    @lombok.Setter
    @lombok.Getter
    private Double fee;
    @lombok.Setter
    @lombok.Getter
    private long durationHours;

    public ExitResponse() {}

    public ExitResponse(String ticketNumber, String licensePlate, LocalDateTime entryTime, LocalDateTime exitTime, double fee, long duration) {
        this.ticketNumber = ticketNumber;
        this.licensePlate = licensePlate;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.fee = fee;
        this.durationHours = duration;
    }
}
