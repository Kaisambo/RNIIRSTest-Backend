package com.example.rniirstest.service.impl;

import com.example.rniirstest.model.Owner;
import com.example.rniirstest.repository.OwnersRepository;
import com.example.rniirstest.service.OwnersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class OwnersServiceImpl implements OwnersService {

    private final OwnersRepository ownerRepository;

    @Autowired
    public OwnersServiceImpl(OwnersRepository ownersRepository) {
        this.ownerRepository = ownersRepository;
    }

    @Override
    @Transactional
    public List<Owner> findAll() {
        return ownerRepository.findAll();
    }

    @Override
    @Transactional
    public Owner getOwnerById(UUID id) {
        return ownerRepository.findById(id);
    }

    @Override
    @Transactional
    public Owner createOwner(Owner owner) {
        return ownerRepository.save(owner);
    }

    @Override
    @Transactional
    public Owner updateOwner(UUID id, Owner owner) {
        owner.setId(id);
        return ownerRepository.save(owner);
    }

    @Override
    @Transactional
    public void deleteOwner(UUID id) {
        ownerRepository.deleteById(id);
    }

    @Override
    @Transactional
    public List<Owner> searchByFullName(String fullName) {
        return ownerRepository.findByFullName(fullName);
    }
}