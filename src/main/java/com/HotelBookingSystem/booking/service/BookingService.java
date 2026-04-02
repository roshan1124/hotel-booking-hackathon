package com.HotelBookingSystem.booking.service;

import com.HotelBookingSystem.booking.entity.BookingEntity;
import java.util.List;

public interface BookingService {

    // Create a new booking
    BookingEntity createBooking(Integer userId, Integer roomId, String checkInDate, String checkOutDate);

    // Get all bookings of a user
    List<BookingEntity> getUserBookings(Integer userId);

    // Get booking by ID
    BookingEntity getBookingById(Integer id);

    // Cancel booking
    void cancelBooking(Integer id);
}