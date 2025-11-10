package com.example.vehicleapp.controller;

import com.example.vehicleapp.model.Vehicle;
import com.example.vehicleapp.model.VehicleStatus;
import com.example.vehicleapp.repository.DealershipRepository;
import com.example.vehicleapp.repository.VehicleRepository;
import com.example.vehicleapp.service.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class VehicleController {
    private final VehicleService service;
    private final DealershipRepository dealershipRepo;
    private final VehicleRepository vehicleRepo;

    public VehicleController(VehicleService service, DealershipRepository dealershipRepo, VehicleRepository vehicleRepo) {
        this.service = service;
        this.dealershipRepo = dealershipRepo;
        this.vehicleRepo = vehicleRepo;
    }

    // VEHICLES
    @GetMapping("/vehicles")
    public List<Vehicle> listVehicles(@RequestParam(required = false) Long dealershipId) {
        if (dealershipId != null) return vehicleRepo.findByDealershipId(dealershipId);
        return service.getAllVehicles();
    }

    @GetMapping("/vehicles/{id}")
    public ResponseEntity<Vehicle> getVehicle(@PathVariable Long id) {
        Vehicle v = service.getVehicle(id);
        if (v == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(v);
    }

    @PostMapping("/vehicles")
    public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle v) {
        Vehicle saved = service.saveVehicle(v);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/vehicles/{id}")
    public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long id, @RequestBody Vehicle v) {
        Vehicle existing = service.getVehicle(id);
        if (existing == null) return ResponseEntity.notFound().build();
        // update fields
        existing.setVin(v.getVin());
        existing.setMake(v.getMake());
        existing.setModel(v.getModel());
        existing.setYear(v.getYear());
        existing.setColor(v.getColor());
        existing.setMileage(v.getMileage());
        existing.setPrice(v.getPrice());
        existing.setDealership(v.getDealership());
        Vehicle saved = service.saveVehicle(existing);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/vehicles/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
        service.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }

    // VEHICLE STATUS API
    @GetMapping("/vehicles/{id}/status")
    public ResponseEntity<VehicleStatus> getStatus(@PathVariable Long id) {
        VehicleStatus s = service.getStatus(id);
        if (s == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(s);
    }

    @PostMapping("/vehicles/{id}/status")
    public ResponseEntity<VehicleStatus> upsertStatus(@PathVariable Long id, @RequestBody VehicleStatus status) {
        try {
            VehicleStatus saved = service.upsertStatus(id, status);
            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    // ANALYTICS
    @GetMapping("/analytics/status-count")
    public List<Map<String, Object>> countByStatus() {
        return service.countByStatus();
    }
}
