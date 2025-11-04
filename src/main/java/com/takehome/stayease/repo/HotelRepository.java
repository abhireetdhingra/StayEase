package com.takehome.stayease.repo;

import com.takehome.stayease.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel,Long>{
    
}
