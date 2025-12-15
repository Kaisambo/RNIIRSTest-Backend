package com.example.rniirstest.service.impl;

import com.example.rniirstest.model.Car;
import com.example.rniirstest.repository.CarsRepository;
import com.example.rniirstest.repository.OwnersRepository;
import com.example.rniirstest.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class CarsServiceImpl implements CarService {

    private final CarsRepository carsRepository;
    private final OwnersRepository ownerRepository;

    @Autowired
    public CarsServiceImpl(CarsRepository carsRepository, OwnersRepository ownersRepository) {
        this.carsRepository = carsRepository;
        this.ownerRepository = ownersRepository;
    }

    @Override
    @Transactional
    public List<Car> getAllCars() {
        return carsRepository.findAll();
    }

    @Override
    @Transactional
    public Car getCarById(UUID id) {
        return carsRepository.findById(id);
    }

    @Override
    @Transactional
    public Car createCar(Car car) {
        return carsRepository.save(car);
    }

    @Override
    @Transactional
    public Car updateCar(UUID id, Car car) {
        car.setId(id);
        if (car.getOwnerId() != null) {
            ownerRepository.findById(car.getOwnerId());
        }
        return carsRepository.save(car);
    }

    @Override
    @Transactional
    public void deleteCar(UUID id) {
        carsRepository.deleteById(id);
    }

    @Override
    @Transactional
    public List<Car> searchByNumberPlate(String numberPlate) {
        return carsRepository.findByNumberPlate(numberPlate);
    }

    @Override
    @Transactional
    public List<Car> getCarsByOwnerId(UUID ownerId) {
        return carsRepository.findByOwnerId(ownerId);
    }
}