package com.parkinglot.repository;

import com.parkinglot.model.ParkingTicket;
import com.parkinglot.model.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {
    Optional<ParkingTicket> findByTicketNumber(String ticketNumber);
    Optional<ParkingTicket> findByLicensePlateAndStatus(String licensePlate, TicketStatus status);

    @Query("Select pt FROM ParkingTicket pt Where pt.status = 'ACTIVE'")
    List<ParkingTicket> findActiveTickets();
}
