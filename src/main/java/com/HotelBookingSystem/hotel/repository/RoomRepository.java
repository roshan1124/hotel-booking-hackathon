package com.HotelBookingSystem.hotel.repository;

import com.HotelBookingSystem.hotel.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<RoomEntity, Integer> {

    // Built-in method - finds rooms by hotel ID
    List<RoomEntity> findByHotelId(Integer hotelId);

    // Built-in method - finds rooms by type
    List<RoomEntity> findByRoomTypeIgnoreCase(String roomType);

    // Built-in method - finds rooms within price range
    List<RoomEntity> findByPricePerNightBetween(Double minPrice, Double maxPrice);
}