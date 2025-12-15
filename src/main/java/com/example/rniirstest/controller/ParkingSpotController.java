package com.example.rniirstest.controller;

import com.example.rniirstest.model.ParkingSpot;
import com.example.rniirstest.repository.ParkingSpotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/parking-spots")
public class ParkingSpotController {

    private final ParkingSpotRepository parkingSpotServiceImpl;

    @Autowired
    public ParkingSpotController(ParkingSpotRepository parkingSpotServiceImpl) {
        this.parkingSpotServiceImpl = parkingSpotServiceImpl;
    }

    @GetMapping
    public List<ParkingSpot> getAllSpots() {
        return parkingSpotServiceImpl.findAll();
    }

    @GetMapping("/{id}")
    public ParkingSpot getSpotById(@PathVariable UUID id) {
        return parkingSpotServiceImpl.findById(id);
    }

    @PostMapping
    public ParkingSpot createSpot(@RequestBody ParkingSpot spot) {
        return parkingSpotServiceImpl.save(spot);
    }

    @PutMapping("/{id}")
    public ParkingSpot updateSpot(@PathVariable UUID id, @RequestBody ParkingSpot spot) {
        spot.setId(id);
        return parkingSpotServiceImpl.save(spot);
    }

    @DeleteMapping("/{id}")
    public void deleteSpot(@PathVariable UUID id) {
        parkingSpotServiceImpl.deleteById(id);
    }

    @GetMapping("/available")
    public List<ParkingSpot> getAvailableSpots() {
        return parkingSpotServiceImpl.findAvailableSpots();
    }
}