package com.HotelBookingSystem.hotel.controller;

import com.HotelBookingSystem.hotel.entity.RoomEntity;
import com.HotelBookingSystem.hotel.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;

    // Get all rooms
    @GetMapping
    public List<RoomEntity> getAllRooms() {
        return roomService.getAllRooms();
    }

    // Get room by ID
    @GetMapping("/{id}")
    public RoomEntity getRoomById(@PathVariable Integer id) {
        return roomService.getRoomById(id);
    }

    // Get rooms by type (Deluxe, Suite, Standard)
    @GetMapping("/type/{roomType}")
    public List<RoomEntity> getRoomsByType(@PathVariable String roomType) {
        return roomService.getRoomsByType(roomType);
    }

    // Get rooms by price range
    @GetMapping("/price-range")
    public List<RoomEntity> getRoomsByPriceRange(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {
        return roomService.getRoomsByPriceRange(minPrice, maxPrice);
    }

    // Get rooms by hotel ID (alternative endpoint)
    @GetMapping("/hotel/{hotelId}")
    public List<RoomEntity> getRoomsByHotelId(@PathVariable Integer hotelId) {
        return roomService.getRoomsByHotelId(hotelId);
    }
}