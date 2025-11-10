package com.example.vehicleapp.service;

import com.example.vehicleapp.model.Vehicle;
import com.example.vehicleapp.model.VehicleStatus;
import com.example.vehicleapp.repository.VehicleRepository;
import com.example.vehicleapp.repository.VehicleStatusRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepo;
    private final VehicleStatusRepository statusRepo;
    private final JdbcTemplate jdbcTemplate;

    public VehicleService(VehicleRepository vehicleRepo, VehicleStatusRepository statusRepo, JdbcTemplate jdbcTemplate) {
        this.vehicleRepo = vehicleRepo;
        this.statusRepo = statusRepo;
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Vehicle> getAllVehicles() { return vehicleRepo.findAll(); }

    public Vehicle getVehicle(Long id) { return vehicleRepo.findById(id).orElse(null); }

    public Vehicle saveVehicle(Vehicle v) { return vehicleRepo.save(v); }

    public void deleteVehicle(Long id) { vehicleRepo.deleteById(id); }

    public VehicleStatus getStatus(Long vehicleId) {
        return statusRepo.findByVehicleId(vehicleId).orElse(null);
    }

    public VehicleStatus upsertStatus(Long vehicleId, VehicleStatus incoming) {
        Vehicle vehicle = vehicleRepo.findById(vehicleId).orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));
        VehicleStatus status = statusRepo.findByVehicleId(vehicleId).orElse(new VehicleStatus());
        status.setVehicle(vehicle);
        status.setStatus(incoming.getStatus());
        status.setAvailable(incoming.getAvailable());
        status.setLocation(incoming.getLocation());
        status.setNotes(incoming.getNotes());
        status.setLastUpdated(Instant.now());
        return statusRepo.save(status);
    }

    // JdbcTemplate analytics example: count per status
    public List<Map<String, Object>> countByStatus() {
        String sql = "SELECT status, COUNT(*) as cnt FROM vehicle_status GROUP BY status";
        return jdbcTemplate.queryForList(sql);
    }
}
