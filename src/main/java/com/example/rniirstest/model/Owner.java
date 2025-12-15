package com.example.rniirstest.model;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Owner {
    private UUID id;
    private String fullName;
    private String phone;
    private String email;
}
