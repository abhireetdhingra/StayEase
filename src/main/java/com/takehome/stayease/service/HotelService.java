package com.takehome.stayease.service;

import com.takehome.stayease.dto.HotelRequestDto;
import com.takehome.stayease.entity.Hotel;
import com.takehome.stayease.entity.User;
import com.takehome.stayease.exception.ResourceNotFoundException;
import com.takehome.stayease.repo.HotelRepository;
import com.takehome.stayease.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;
    private final UserRepository userRepository; // ✅ Inject UserRepository to fetch manager

    public HotelService(HotelRepository hotelRepository, UserRepository userRepository) {
        this.hotelRepository = hotelRepository;
        this.userRepository = userRepository;
    }

    public Hotel createHotel(HotelRequestDto dto) {
        Hotel hotel = new Hotel();
        hotel.setName(dto.getName());
        hotel.setLocation(dto.getLocation());
        hotel.setDescription(dto.getDescription());
        hotel.setTotalRooms(dto.getTotalRooms());
        hotel.setAvailableRooms(dto.getAvailableRooms());
    
        if (dto.getManagerId() != null) {
            User manager = userRepository.findById(dto.getManagerId())
                .orElseThrow(() -> new ResourceNotFoundException("Manager not found"));
            hotel.setManager(manager); // ✅ Assign manager
        }
    
        return hotelRepository.save(hotel);
    }
    
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }
    

    public Hotel updateHotel(Long id, HotelRequestDto dto) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found"));

        hotel.setName(dto.getName());
        hotel.setAvailableRooms(dto.getAvailableRooms());
        return hotelRepository.save(hotel);
    }

    public void deleteHotel(Long id) {
        hotelRepository.deleteById(id);
    }
}