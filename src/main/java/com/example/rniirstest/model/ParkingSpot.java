package com.example.rniirstest.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSpot {
    private UUID id;
    private String Number;
    private Boolean isOccupied;
    private UUID currentBookingId;
}