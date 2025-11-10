package com.example.vehicleapp.repository;

import com.example.vehicleapp.model.Dealership;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealershipRepository extends JpaRepository<Dealership, Long> {
}
