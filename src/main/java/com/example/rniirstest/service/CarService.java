package com.example.rniirstest.service;


import com.example.rniirstest.model.Car;

import java.util.List;
import java.util.UUID;

public interface CarService {
    List<Car> getAllCars();

    Car getCarById(UUID id);

    Car createCar(Car car);

    Car updateCar(UUID id, Car car);

    void deleteCar(UUID id);

    List<Car> searchByNumberPlate(String numberPlate);

    List<Car> getCarsByOwnerId(UUID ownerId);
}