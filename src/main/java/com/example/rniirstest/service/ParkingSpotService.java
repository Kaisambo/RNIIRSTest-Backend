package com.example.rniirstest.service;

import com.example.rniirstest.model.ParkingSpot;

import java.util.List;
import java.util.UUID;

public interface ParkingSpotService {
    List<ParkingSpot> getAllSpots();

    ParkingSpot getSpotById(UUID id);

    ParkingSpot createSpot(ParkingSpot spot);

    ParkingSpot updateSpot(UUID id, ParkingSpot spot);

    void deleteSpot(UUID id);

    List<ParkingSpot> getAvailableSpots();
}