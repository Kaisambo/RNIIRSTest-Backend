package com.example.rniirstest.service.impl;

import com.example.rniirstest.dto.BookingCreateRequest;
import com.example.rniirstest.dto.BookingDto;
import com.example.rniirstest.repository.BookingRepository;
import com.example.rniirstest.repository.CarsRepository;
import com.example.rniirstest.repository.ParkingSpotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.rniirstest.model.ParkingSpot;
import com.example.rniirstest.service.BookingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;


    @Autowired
    public BookingServiceImpl(BookingRepository bookingRepository)
    {
        this.bookingRepository = bookingRepository;
    }

    @Override
    @Transactional
    public List<BookingDto> getAllBookings() {
        return bookingRepository.findAllWithDetails();
    }

    @Override
    @Transactional
    public BookingDto getBookingById(UUID id) {
        return bookingRepository.findById(id);
    }

    @Override
    @Transactional
    public BookingCreateRequest saveRequest(BookingCreateRequest bookingDto) {
        return bookingRepository.saveRequest(bookingDto);
    }

    @Override
    @Transactional
    public BookingDto save(BookingDto bookingDto) {
        return bookingRepository.save(bookingDto);
    }

    @Override
    @Transactional
    public List<BookingDto> getBookingsByOwnerFullName(String ownerFullName) {
        return bookingRepository.findBookingsByOwnerFullName(ownerFullName);
    }

    @Override
    @Transactional
    public List<BookingDto> getBookingsByCarNumberPLate(String carNumberPlate) {
        return bookingRepository.findBookingsByCarNumberPlate(carNumberPlate);
    }

    @Override
    @Transactional
    public BookingCreateRequest createBooking(BookingCreateRequest request) {
        if (request.getStartTime().isAfter(request.getEndTime())) {
            throw new IllegalArgumentException("Дата начала не может быть позже даты окончания");
        }

        return bookingRepository.saveRequest(request);
    }

    @Override
    @Transactional
    public BookingDto releaseSpot(UUID bookingId) {
        BookingDto existing = bookingRepository.findById(bookingId);

        if (existing == null) {
            throw new RuntimeException("Бронь не найдена");
        }

        if (existing.getEndTime() != null) {
            throw new RuntimeException("Бронь уже завершена");
        }

        return bookingRepository.releaseSpot(bookingId);
    }

    @Override
    @Transactional
    public BookingDto payBooking(UUID bookingId) {
        bookingRepository.markAsPaid(bookingId);
        return bookingRepository.findById(bookingId);
    }

    @Override
    @Transactional
    public void deleteBooking(UUID id) {
        bookingRepository.deleteById(id);
    }
}