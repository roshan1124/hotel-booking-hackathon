package com.HotelBookingSystem.hotel.service;

import com.HotelBookingSystem.hotel.entity.RoomEntity;
import com.HotelBookingSystem.hotel.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Override
    public List<RoomEntity> getAllRooms() {
        return roomRepository.findAll();
    }

    @Override
    public RoomEntity getRoomById(Integer id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found with id: " + id));
    }

    @Override
    public List<RoomEntity> getRoomsByHotelId(Integer hotelId) {
        return roomRepository.findByHotelId(hotelId);
    }

    @Override
    public List<RoomEntity> getRoomsByType(String roomType) {
        return roomRepository.findByRoomTypeIgnoreCase(roomType);
    }

    @Override
    public List<RoomEntity> getRoomsByPriceRange(Double minPrice, Double maxPrice) {
        return roomRepository.findByPricePerNightBetween(minPrice, maxPrice);
    }
}