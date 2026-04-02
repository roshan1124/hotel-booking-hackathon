package com.HotelBookingSystem.hotel.repository;

import com.HotelBookingSystem.hotel.entity.HotelEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<HotelEntity, Integer> {

    // Find hotels by location (case insensitive)
    List<HotelEntity> findByLocationContainingIgnoreCase(String location);

    // Find hotels with rating greater than or equal
    List<HotelEntity> findByRatingGreaterThanEqual(Double rating);
}