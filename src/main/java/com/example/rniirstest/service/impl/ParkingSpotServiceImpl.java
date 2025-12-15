package com.example.rniirstest.service.impl;

import com.example.rniirstest.model.ParkingSpot;
import com.example.rniirstest.repository.ParkingSpotRepository;
import com.example.rniirstest.service.ParkingSpotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ParkingSpotServiceImpl implements ParkingSpotService {

    private final ParkingSpotRepository parkingSpotRepository;

    @Autowired
    public ParkingSpotServiceImpl(ParkingSpotRepository parkingSpotRepository) {
        this.parkingSpotRepository = parkingSpotRepository;
    }

    @Override
    @Transactional
    public List<ParkingSpot> getAllSpots() {
        return parkingSpotRepository.findAll();
    }

    @Override
    @Transactional
    public ParkingSpot getSpotById(UUID id) {
        return parkingSpotRepository.findById(id);
    }

    @Override
    @Transactional
    public ParkingSpot createSpot(ParkingSpot spot) {
        return parkingSpotRepository.save(spot);
    }

    @Override
    @Transactional
    public ParkingSpot updateSpot(UUID id, ParkingSpot spot) {
        spot.setId(id);
        return parkingSpotRepository.save(spot);
    }

    @Override
    @Transactional
    public void deleteSpot(UUID id) {
        parkingSpotRepository.deleteById(id);
    }

    @Override
    @Transactional
    public List<ParkingSpot> getAvailableSpots() {
        return parkingSpotRepository.findAvailableSpots();
    }
}