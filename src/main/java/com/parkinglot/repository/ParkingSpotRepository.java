package com.parkinglot.repository;

import com.parkinglot.model.ParkingSpot;
import com.parkinglot.model.SpotStatus;
import com.parkinglot.model.VehicleType;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingSpotRepository extends JpaRepository<ParkingSpot,Long> {
    List<ParkingSpot> findByStatusAndSupportedVehicleTypeGreaterThanEqual(SpotStatus status, VehicleType vehicleType);

    Optional<ParkingSpot> findBySpotnumber(String spotnumber);

    @Query("SELECT COUNT(ps) FROM ParkingSpot ps WHERE ps.status = 'AVAILABLE' AND ps.supportedVehicleType >= :vehicleType")
    int countAvailableSpotsByVehicleType(@Param("vehicleType") VehicleType vehicleType);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT ps FROM ParkingSpot ps WHERE ps.id = :id")
    Optional<ParkingSpot> findByIDWithLock(@Param("id") Long id);

    List<ParkingSpot> findByStatus(SpotStatus status);
}
