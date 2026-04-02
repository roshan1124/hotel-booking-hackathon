package com.HotelBookingSystem.hotel.controller;

import com.HotelBookingSystem.hotel.entity.HotelEntity;
import com.HotelBookingSystem.hotel.entity.RoomEntity;
import com.HotelBookingSystem.hotel.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    // Get all hotels
    @GetMapping
    public List<HotelEntity> getAllHotels() {
        return hotelService.getAllHotels();
    }

    // Get hotel by ID
    @GetMapping("/{id}")
    public HotelEntity getHotelById(@PathVariable Integer id) {
        return hotelService.getHotelById(id);
    }

    // Search hotels by location
    @GetMapping("/search")
    public List<HotelEntity> searchByLocation(@RequestParam String location) {
        return hotelService.searchHotelsByLocation(location);
    }

    // Get hotels by minimum rating
    @GetMapping("/rating")
    public List<HotelEntity> getHotelsByRating(@RequestParam Double minRating) {
        return hotelService.getHotelsByMinRating(minRating);
    }

    // Get all rooms of a specific hotel
    @GetMapping("/{hotelId}/rooms")
    public List<RoomEntity> getRoomsByHotel(@PathVariable Integer hotelId) {
        return hotelService.getRoomsByHotelId(hotelId);
    }
}