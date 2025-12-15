package com.example.rniirstest.service;

import com.example.rniirstest.model.Owner;

import java.util.List;
import java.util.UUID;

public interface OwnersService {
    List<Owner> findAll();

    Owner getOwnerById(UUID id);

    Owner createOwner(Owner owner);

    Owner updateOwner(UUID id, Owner owner);

    void deleteOwner(UUID id);

    List<Owner> searchByFullName(String fullName);

}
