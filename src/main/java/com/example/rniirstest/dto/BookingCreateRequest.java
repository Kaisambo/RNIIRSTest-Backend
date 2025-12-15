package com.example.rniirstest.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class BookingCreateRequest {
    private UUID id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Boolean isPaid;


    private UUID carId;
    private UUID spotId;
}