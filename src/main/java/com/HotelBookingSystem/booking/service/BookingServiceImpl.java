package com.HotelBookingSystem.booking.service;

import com.HotelBookingSystem.booking.entity.BookingEntity;
import com.HotelBookingSystem.booking.repository.BookingRepository;
import com.HotelBookingSystem.hotel.entity.RoomEntity;
import com.HotelBookingSystem.hotel.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Override
    public BookingEntity createBooking(Integer userId, Integer roomId, String checkInDateStr, String checkOutDateStr) {

        // Parse dates
        LocalDate checkInDate = LocalDate.parse(checkInDateStr);
        LocalDate checkOutDate = LocalDate.parse(checkOutDateStr);

        // Validate dates
        if (checkInDate.isAfter(checkOutDate)) {
            throw new RuntimeException("Check-in date must be before check-out date");
        }

        if (checkInDate.isBefore(LocalDate.now())) {
            throw new RuntimeException("Check-in date cannot be in the past");
        }

        // Check if room exists
        RoomEntity room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found with id: " + roomId));

        // Check if room is already booked for these dates
        List<BookingEntity> conflictingBookings = bookingRepository.findConflictingBookings(
                roomId, checkInDate, checkOutDate);

        if (!conflictingBookings.isEmpty()) {
            throw new RuntimeException("Room is already booked for selected dates");
        }

        // Calculate total price
        long nights = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        Double totalPrice = nights * room.getPricePerNight();

        // Create booking
        BookingEntity booking = new BookingEntity();
        booking.setUserId(userId);
        booking.setRoomId(roomId);
        booking.setCheckInDate(checkInDate);
        booking.setCheckOutDate(checkOutDate);
        booking.setTotalPrice(totalPrice);
        booking.setBookingStatus("CONFIRMED");

        return bookingRepository.save(booking);
    }

    @Override
    public List<BookingEntity> getUserBookings(Integer userId) {
        return bookingRepository.findByUserId(userId);
    }

    @Override
    public BookingEntity getBookingById(Integer id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
    }

    @Override
    public void cancelBooking(Integer id) {
        BookingEntity booking = getBookingById(id);
        booking.setBookingStatus("CANCELLED");
        bookingRepository.save(booking);
    }
}