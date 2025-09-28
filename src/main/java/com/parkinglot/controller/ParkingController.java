package com.parkinglot.controller;

import com.parkinglot.dto.*;
import com.parkinglot.model.ParkingSpot;
import com.parkinglot.model.ParkingTicket;
import com.parkinglot.model.SpotStatus;
import com.parkinglot.model.Vehicle;
import com.parkinglot.service.ParkingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/parking")
@Validated
public class ParkingController {

    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @PostMapping("/entry")
    public ResponseEntity<ParkingResponse> vehicleEntry(@Valid @RequestBody ParkingRequest parkingRequest) {
        try{
            ParkingResponse response = parkingService.parkVehicle(parkingRequest);
            return ResponseEntity.ok(response);
        }catch(RuntimeException e){
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/exit/{ticketNumber}")
    public ResponseEntity<?> vehicleExit(@PathVariable String ticketNumber) {
        try{
            ExitResponse response = parkingService.exitVehicle(ticketNumber);
            return ResponseEntity.ok(response);
        }catch(RuntimeException e){
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/availability")
    public ResponseEntity<AvailabilityResponse> getAvailability() {
        AvailabilityResponse response = parkingService.getAvailability();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/active-tickets")
    public ResponseEntity<List<ParkingTicket>> getActiveTickets() {
        List<ParkingTicket> activeTickets = parkingService.getActiveTickets();
        return ResponseEntity.ok(activeTickets);
    }

    @PostMapping("/admin/spots")
    public ResponseEntity<?> createParkingSpot(@Valid @RequestBody CreateSpotRequest request) {
        try {
            ParkingSpot spot = parkingService.addParkingSpot(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(spot);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/admin/spots")
    public ResponseEntity<List<ParkingSpot>> getAllParkingSpots() {
        List<ParkingSpot> spots = parkingService.getAllParkingSpots();
        return ResponseEntity.ok(spots);
    }

    @GetMapping("/admin/spots/available")
    public ResponseEntity<List<ParkingSpot>> getAvailableSpots() {
        List<ParkingSpot> spots = parkingService.getAvailableSpots();
        return ResponseEntity.ok(spots);
    }

    @PutMapping("/admin/spots/{spotId}/status")
    public ResponseEntity<?> updateSpotStatus(@PathVariable Long spotId, @RequestParam SpotStatus status) {
        try {
            ParkingSpot spot = parkingService.updateSpotStatus(spotId, status);
            return ResponseEntity.ok(spot);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/admin/vehicles")
    public ResponseEntity<?> createVehicle(@Valid @RequestBody VehicleRequest request) {
        try {
            Vehicle vehicle = parkingService.addVehicle(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(vehicle);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/admin/vehicles")
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        List<Vehicle> vehicles = parkingService.getAllVehicles();
        return ResponseEntity.ok(vehicles);
    }
}
