package com.parkinglot.service;

import com.parkinglot.dto.*;
import com.parkinglot.model.*;
import com.parkinglot.repository.ParkingSpotRepository;
import com.parkinglot.repository.ParkingTicketRepository;
import com.parkinglot.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class ParkingService {
    private final ParkingSpotRepository spotrepository;
    private final ParkingTicketRepository ticketRepository;
    private final FeeCalculatorService feeCalculatorService;
    private final VehicleRepository vehicleRepository;
    private final ReentrantLock allocationLock = new ReentrantLock();

    public ParkingService(ParkingSpotRepository spotrepository, ParkingTicketRepository ticketRepository, FeeCalculatorService feeCalculatorService, VehicleRepository vehicleRepository) {
        this.spotrepository = spotrepository;
        this.ticketRepository = ticketRepository;
        this.feeCalculatorService = feeCalculatorService;
        this.vehicleRepository = vehicleRepository;
    }

    public ParkingResponse parkVehicle(ParkingRequest request) {
        allocationLock.lock();
        try{
            ticketRepository.findByLicensePlateAndStatus(request.getLicensePlate(), TicketStatus.ACTIVE).ifPresent(ticket -> {
                throw new IllegalStateException("Vehicle is already parked.");
            });

            ParkingSpot spot = spotrepository.findByStatusAndSupportedVehicleTypeGreaterThanEqual(SpotStatus.AVAILABLE, request.getVehicleType()).stream().min(Comparator.comparing(ParkingSpot::getFloor).thenComparing(ParkingSpot::getSpotnumber)).orElseThrow(()-> new RuntimeException("No available parking spots"));
            spot.setStatus(SpotStatus.OCCUPIED);
            spotrepository.save(spot);

            ParkingTicket ticket = new ParkingTicket();
            ticket.setLicensePlate(request.getLicensePlate());
            ticket.setVehicleType(request.getVehicleType());
            ticket.setParkingSpot(spot);
            ticket.setStatus(TicketStatus.ACTIVE);
            ticket = ticketRepository.save(ticket);

            return new ParkingResponse(ticket.getTicketNumber(),spot.getSpotnumber(),spot.getFloor(),ticket.getEntryTime());

        }finally {
            allocationLock.unlock();
        }

    }

    public ExitResponse exitVehicle(String ticketNumber){
        ParkingTicket ticket = ticketRepository.findByTicketNumber(ticketNumber).orElseThrow(()-> new RuntimeException("Ticket not found"));
        if(ticket.getStatus() == TicketStatus.COMPLETED){
            throw new IllegalStateException("Vehicle already exited");
        }

        double fee = feeCalculatorService.calculateFee(ticket);
        ticket.setFee(fee);
        ticket.markExit();

        ParkingSpot spot = ticket.getParkingSpot();
        spot.setStatus(SpotStatus.AVAILABLE);
        spot.setCurrentTicket(null);
        spotrepository.save(spot);
        ticketRepository.save(ticket);

        long duration = Duration.between(ticket.getEntryTime(),ticket.getExitTime()).toHours();

        return new ExitResponse(ticket.getTicketNumber(),ticket.getLicensePlate(),ticket.getEntryTime(),ticket.getExitTime(),fee,duration);
    }

    public AvailabilityResponse getAvailability(){
        Map<VehicleType, Integer> availabilityMap = new HashMap<>();
        for(VehicleType type : VehicleType.values()){
            int count = spotrepository.countAvailableSpotsByVehicleType(type);
            availabilityMap.put(type, count);
        }
        int totalCapacity = (int) spotrepository.count();
        return new AvailabilityResponse(availabilityMap,totalCapacity);
    }

    public List<ParkingTicket> getActiveTickets() {
        return ticketRepository.findActiveTickets();
    }

    public ParkingSpot addParkingSpot(CreateSpotRequest request) {
        if (spotrepository.findBySpotnumber(request.getSpotnumber()).isPresent()) {
            throw new RuntimeException("Parking spot with number " + request.getSpotnumber() + " already exists");
        }

        ParkingSpot spot = new ParkingSpot(
                request.getSpotnumber(),
                request.getSpotType(),
                request.getSupportedVehicleType(),
                request.getFloor()
        );
        spot.setHandicapAccessible(request.isHandicapAccessible());

        return spotrepository.save(spot);
    }

    public List<ParkingSpot> getAllParkingSpots() {
        return spotrepository.findAll();
    }

    public List<ParkingSpot> getAvailableSpots() {
        return spotrepository.findByStatus(SpotStatus.AVAILABLE);
    }

    public Vehicle addVehicle(VehicleRequest request) {
        if (vehicleRepository.existsById(request.getLicensePlate())) {
            throw new RuntimeException("Vehicle with license plate " + request.getLicensePlate() + " already exists");
        }

        Vehicle vehicle = new Vehicle(
                request.getLicensePlate(),
                request.getVehicleType(),
                request.getMake(),
                request.getModel()
        );

        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Update spot status (for maintenance)
    public ParkingSpot updateSpotStatus(Long spotId, SpotStatus status) {
        ParkingSpot spot = spotrepository.findById(spotId)
                .orElseThrow(() -> new RuntimeException("Parking spot not found"));

        spot.setStatus(status);
        return spotrepository.save(spot);
    }

}
