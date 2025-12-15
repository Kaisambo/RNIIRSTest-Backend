package com.example.rniirstest.controller;

import com.example.rniirstest.model.Owner;
import com.example.rniirstest.repository.OwnersRepository;
import com.example.rniirstest.service.impl.OwnersServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/owners")
public class OwnersController {

    @Autowired
    public OwnersController(OwnersServiceImpl ownersServiceImpl) {
        this.ownersServiceImpl = ownersServiceImpl;
    }

    private final OwnersServiceImpl ownersServiceImpl;

    @GetMapping
    public List<Owner> getAllOwners() {
        return ownersServiceImpl.findAll();
    }

    @GetMapping("/{id}")
    public Owner getOwnerById(@PathVariable UUID id) {
        return ownersServiceImpl.getOwnerById(id);
    }

    @PostMapping
    public Owner createOwner(@RequestBody Owner owner) {
        return ownersServiceImpl.createOwner(owner);
    }

    @PutMapping("/{id}")
    public Owner updateOwner(@PathVariable UUID id, @RequestBody Owner owner) {
        owner.setId(id);
        return ownersServiceImpl.updateOwner(id, owner);
    }

    @DeleteMapping("/{id}")
    public void deleteOwner(@PathVariable UUID id) {
        ownersServiceImpl.deleteOwner(id);
    }

    @GetMapping("/search")
    public List<Owner> searchOwners(@RequestParam String fullName) {
        return ownersServiceImpl.searchByFullName(fullName);
    }
}