package com.example.rniirstest.controller;

import com.example.rniirstest.model.Car;
import com.example.rniirstest.service.impl.CarsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarsServiceImpl carsServiceImpl;

    @Autowired
    public CarController(CarsServiceImpl carsServiceImpl) {
        this.carsServiceImpl = carsServiceImpl;
    }

    @GetMapping
    public List<Car> getAllCars() {
        return carsServiceImpl.getAllCars();
    }

    @GetMapping("/{id}")
    public Car getCarById(@PathVariable UUID id) {
        return carsServiceImpl.getCarById(id);
    }

    @PostMapping
    public Car createCar(@RequestBody Car car) {
        return carsServiceImpl.createCar(car);
    }

    @PutMapping("/{id}")
    public Car updateCar(@PathVariable UUID id, @RequestBody Car car) {
        return carsServiceImpl.updateCar(id, car);
    }

    @DeleteMapping("/{id}")
    public void deleteCar(@PathVariable UUID id) {
        carsServiceImpl.deleteCar(id);
    }

    @GetMapping("/search")
    public List<Car> searchByNumber(@RequestParam String number) {
        return carsServiceImpl.searchByNumberPlate(number);
    }

    @GetMapping("/owner/{ownerId}")
    public List<Car> getCarsByOwnerId(@PathVariable UUID ownerId) {
        return carsServiceImpl.getCarsByOwnerId(ownerId);
    }
}