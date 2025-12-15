package com.example.rniirstest.model;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {
    private UUID id;
    private String numberPlate;
    private String model;
    private String color;
    private UUID ownerId;

}
