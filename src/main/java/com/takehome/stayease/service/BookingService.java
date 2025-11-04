package com.takehome.stayease.service;

import java.time.LocalDate;
import com.takehome.stayease.dto.BookingRequestDto;
import com.takehome.stayease.dto.BookingResponseDto;
import com.takehome.stayease.entity.*;
import com.takehome.stayease.exception.ResourceNotFoundException;
import com.takehome.stayease.repo.HotelBookingRepository;
import com.takehome.stayease.repo.HotelRepository;
import com.takehome.stayease.repo.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BookingService {

    private final HotelBookingRepository bookingRepo;
    private final HotelRepository hotelRepo;
    private final UserRepository userRepo;

    public BookingService(HotelBookingRepository bookingRepo, HotelRepository hotelRepo, UserRepository userRepo) {
        this.bookingRepo = bookingRepo;
        this.hotelRepo = hotelRepo;
        this.userRepo = userRepo;
    }

    public BookingResponseDto createBooking(Long hotelId, BookingRequestDto dto, String email) {
        Hotel hotel = hotelRepo.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found"));

        if (hotel.getAvailableRooms() <= 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No rooms available");
        }

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Booking booking = new Booking();
        booking.setHotel(hotel);
        booking.setUser(user);
        booking.setCheckInDate(LocalDate.parse(dto.getCheckInDate()));
        booking.setCheckOutDate(LocalDate.parse(dto.getCheckOutDate()));

        hotel.setAvailableRooms(hotel.getAvailableRooms() - 1);
        hotelRepo.save(hotel);
        Booking saved = bookingRepo.save(booking);

        return new BookingResponseDto(
                saved.getId(),
                hotel.getName(),
                saved.getCheckInDate().toString(),
                saved.getCheckOutDate().toString()
        );
    }

    public Booking getBooking(Long id, String email) {
        Booking booking = bookingRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
    
        User currentUser = userRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    
        switch (currentUser.getRole()) {
            case CUSTOMER:
                if (!booking.getUser().getId().equals(currentUser.getId())) {
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your booking");
                }
                break;
    
            case HOTEL_MANAGER:
               if (!booking.getHotel().getManager().getId().equals(currentUser.getId())) {
    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your hotel");
}

                break;
    
            case ADMIN:
                // Admin can access all bookings — ✅ Add this!
                break;
    
            default:
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }
    
        return booking;
    }
    
    public void cancelBooking(Long id, String email) {
        User currentUser = userRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    
        Role role = currentUser.getRole();
    
        // ✅ Return immediately if customer
        if (role == Role.CUSTOMER) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Customers cannot cancel bookings");
        }
    
        Booking booking = bookingRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
    
        // ✅ Managers and Admins are allowed
        Hotel hotel = booking.getHotel();
        hotel.setAvailableRooms(hotel.getAvailableRooms() + 1);
        hotelRepo.save(hotel);
        bookingRepo.deleteById(id);
    }
    
}