package com.HotelBookingSystem.hotel.service;

import com.HotelBookingSystem.hotel.entity.RoomEntity;
import java.util.List;

public interface RoomService {

    List<RoomEntity> getAllRooms();

    RoomEntity getRoomById(Integer id);

    List<RoomEntity> getRoomsByHotelId(Integer hotelId);

    List<RoomEntity> getRoomsByType(String roomType);

    List<RoomEntity> getRoomsByPriceRange(Double minPrice, Double maxPrice);
}