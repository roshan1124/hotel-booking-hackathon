package com.HotelBookingSystem.booking.repository;

import com.HotelBookingSystem.booking.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<BookingEntity, Integer> {

    // Find all bookings for a specific user
    List<BookingEntity> findByUserId(Integer userId);

    // Find all bookings for a specific room
    List<BookingEntity> findByRoomId(Integer roomId);

    // Find bookings by status
    List<BookingEntity> findByBookingStatus(String status);

    // Check if room is already booked for given dates
    @Query("SELECT b FROM BookingEntity b WHERE b.roomId = :roomId " +
            "AND b.bookingStatus = 'CONFIRMED' " +
            "AND ((b.checkInDate <= :checkOut AND b.checkOutDate >= :checkIn))")
    List<BookingEntity> findConflictingBookings(@Param("roomId") Integer roomId,
                                                @Param("checkIn") LocalDate checkIn,
                                                @Param("checkOut") LocalDate checkOut);
}