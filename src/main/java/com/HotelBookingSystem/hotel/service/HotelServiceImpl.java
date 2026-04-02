package com.HotelBookingSystem.hotel.service;

import com.HotelBookingSystem.hotel.entity.HotelEntity;
import com.HotelBookingSystem.hotel.entity.RoomEntity;
import com.HotelBookingSystem.hotel.repository.HotelRepository;
import com.HotelBookingSystem.hotel.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Override
    public List<HotelEntity> getAllHotels() {
        return hotelRepository.findAll();
    }

    @Override
    public HotelEntity getHotelById(Integer id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found with id: " + id));
    }

    @Override
    public List<HotelEntity> searchHotelsByLocation(String location) {
        return hotelRepository.findByLocationContainingIgnoreCase(location);
    }

    @Override
    public List<HotelEntity> getHotelsByMinRating(Double rating) {
        return hotelRepository.findByRatingGreaterThanEqual(rating);
    }

    @Override
    public List<RoomEntity> getRoomsByHotelId(Integer hotelId) {
        return roomRepository.findByHotelId(hotelId);
    }
}