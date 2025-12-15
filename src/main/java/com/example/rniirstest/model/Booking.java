package com.example.rniirstest.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
    private UUID id;
    private UUID carId;
    private UUID spotId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Boolean isPaid;
    private LocalDateTime createdAt;
}