package com.HotelBookingSystem.hotel.service;

import com.HotelBookingSystem.hotel.entity.HotelEntity;
import com.HotelBookingSystem.hotel.entity.RoomEntity;
import java.util.List;

public interface HotelService {
    List<HotelEntity> getAllHotels();
    HotelEntity getHotelById(Integer id);
    List<HotelEntity> searchHotelsByLocation(String location);
    List<HotelEntity> getHotelsByMinRating(Double rating);
    List<RoomEntity> getRoomsByHotelId(Integer hotelId);
}