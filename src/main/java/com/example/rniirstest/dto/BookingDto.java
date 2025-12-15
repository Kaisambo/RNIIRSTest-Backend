package com.example.rniirstest.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class BookingDto {
    private UUID id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Boolean isPaid;
    private LocalDateTime createdAt;

    private CarDto car;
    private SpotDto spot;


    @Getter
    @Setter
    public static class CarDto {
        private UUID id;
        private String numberPlate;
        private String model;
        private String color;
        private OwnerDto owner;

    }
    @Getter
    @Setter
    public static class OwnerDto {
        private UUID id;
        private String fullName;

    }
    @Getter
    @Setter
    public static class SpotDto {
        private UUID id;
        private String number;
        private boolean isOccupied;
    }
}