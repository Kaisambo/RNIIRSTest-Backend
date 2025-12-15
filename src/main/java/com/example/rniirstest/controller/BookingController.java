package com.example.rniirstest.controller;

import com.example.rniirstest.dto.BookingCreateRequest;
import com.example.rniirstest.dto.BookingDto;
import com.example.rniirstest.service.impl.BookingServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingServiceImpl bookingServiceImpl;

    @Autowired
    public BookingController(BookingServiceImpl bookingServiceImpl) {
        this.bookingServiceImpl = bookingServiceImpl;
    }

    @GetMapping
    public List<BookingDto> getAllBookings() {
        return bookingServiceImpl.getAllBookings();
    }

    @PostMapping
    public BookingCreateRequest createBooking(@RequestBody BookingCreateRequest booking) {
        return bookingServiceImpl.saveRequest(booking);
    }

    @PutMapping("/{id}")
    public BookingDto updateBooking(@PathVariable UUID id, @RequestBody BookingDto booking) {
        booking.setId(id);
        return bookingServiceImpl.save(booking);
    }

    @DeleteMapping("/{id}")
    public void deleteBooking(@PathVariable UUID id) {
        bookingServiceImpl.deleteBooking(id);
    }
    @PutMapping("/{id}/release")
    public ResponseEntity<?> releaseSpot(@PathVariable UUID id) {
        try {
            BookingDto updatedBooking = bookingServiceImpl.releaseSpot(id);
            return ResponseEntity.ok(updatedBooking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{id}/pay")
    public BookingDto payBooking(@PathVariable UUID id) {
        bookingServiceImpl.payBooking(id);
        return bookingServiceImpl.getBookingById(id);
    }

    @GetMapping("search/{carNumberPlate}")
    public List<BookingDto> getBookingsByCarNumberPLate(@PathVariable String carNumberPlate) {
        return bookingServiceImpl.getBookingsByCarNumberPLate(carNumberPlate);
    }
    @GetMapping("/search-by-owner/{ownerFullName}")
    public List<BookingDto> getBookingsByOwnerFullName(@PathVariable String ownerFullName) {
        return bookingServiceImpl.getBookingsByOwnerFullName(ownerFullName);
    }
}