package com.example.rniirstest.service;

import com.example.rniirstest.dto.BookingCreateRequest;
import com.example.rniirstest.dto.BookingDto;
import com.example.rniirstest.model.Booking;

import java.util.List;
import java.util.UUID;

public interface BookingService {

    List<BookingDto> getAllBookings();

    BookingDto getBookingById(UUID id);

    BookingCreateRequest saveRequest(BookingCreateRequest bookingDto);

    BookingDto save(BookingDto bookingDto);

    List<BookingDto> getBookingsByOwnerFullName(String ownerFullName);

    List<BookingDto> getBookingsByCarNumberPLate(String carNumberPlate);

    BookingCreateRequest createBooking(BookingCreateRequest booking);

    BookingDto releaseSpot(UUID bookingId);

    BookingDto payBooking(UUID bookingId);

    void deleteBooking(UUID id);


}
