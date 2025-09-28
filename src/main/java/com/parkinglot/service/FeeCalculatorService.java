package com.parkinglot.service;

import com.parkinglot.model.ParkingTicket;
import com.parkinglot.model.VehicleType;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class FeeCalculatorService {

    private static final Map<VehicleType,Double> Hourly_rate = Map.of(
        VehicleType.MOTORCYCLE, 1.0,
        VehicleType.CAR, 2.0,
        VehicleType.SUV, 3.0,
        VehicleType.BUS, 5.0,
        VehicleType.TRUCK, 7.0
    );

    private static final double MAX_DAILY_FEE = 20.0;

    public double calculateFee(ParkingTicket ticket) {
        LocalDateTime exitTime = LocalDateTime.now();
        Duration duration = Duration.between(ticket.getEntryTime(), exitTime);

        double hours = Math.ceil(duration.toMinutes() / 60.0);
        double rate = Hourly_rate.getOrDefault(ticket.getVehicleType(), 5.0);

        double fee = hours * rate;

        double days = Math.floor(hours / 24);
        if (days >= 1) {
            fee = days * MAX_DAILY_FEE + Math.min(fee - (days * 24 * rate), MAX_DAILY_FEE);
        } else {
            fee = Math.min(fee, MAX_DAILY_FEE);
        }

        return Math.round(fee*100.0)/100.0;

    }
}
