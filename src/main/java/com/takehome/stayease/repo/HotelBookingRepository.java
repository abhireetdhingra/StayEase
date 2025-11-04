package com.takehome.stayease.repo;

import com.takehome.stayease.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelBookingRepository extends JpaRepository<Booking,Long>{
    
}
