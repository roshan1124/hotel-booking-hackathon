package com.HotelBookingSystem.booking.controller;

import com.HotelBookingSystem.booking.entity.BookingEntity;
import com.HotelBookingSystem.booking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // Create a new booking
    @PostMapping
    public BookingEntity createBooking(@RequestParam Integer userId,
                                       @RequestParam Integer roomId,
                                       @RequestParam String checkInDate,
                                       @RequestParam String checkOutDate) {
        System.out.println("Received: userId=" + userId + ", roomId=" + roomId); // Add this debug line
        return bookingService.createBooking(userId, roomId, checkInDate, checkOutDate);
    }

    // Get all bookings for a specific user
    @GetMapping("/user/{userId}")
    public List<BookingEntity> getUserBookings(@PathVariable Integer userId) {
        return bookingService.getUserBookings(userId);
    }

    // Get booking by ID
    @GetMapping("/{id}")
    public BookingEntity getBookingById(@PathVariable Integer id) {
        return bookingService.getBookingById(id);
    }

    // Cancel a booking
    @DeleteMapping("/{id}")
    public String cancelBooking(@PathVariable Integer id) {
        bookingService.cancelBooking(id);
        return "Booking cancelled successfully";
    }
}