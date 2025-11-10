package com.example.vehicleapp.repository;

import com.example.vehicleapp.model.VehicleStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehicleStatusRepository extends JpaRepository<VehicleStatus, Long> {
    Optional<VehicleStatus> findByVehicleId(Long vehicleId);
}
