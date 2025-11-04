package com.takehome.stayease.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.ResponseStatus;
import com.takehome.stayease.dto.BookingRequestDto;
import com.takehome.stayease.dto.BookingResponseDto;
import com.takehome.stayease.entity.Booking;
import com.takehome.stayease.service.BookingService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/{hotelId}")
    public BookingResponseDto bookRoom(@PathVariable Long hotelId,
                                       @RequestBody BookingRequestDto dto,
                                       @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails == null) throw new RuntimeException("User not logged in"); // TEMP DEBUG
        return bookingService.createBooking(hotelId, dto, userDetails.getUsername());
    }

    @GetMapping("/{id}")
    public BookingResponseDto getBooking(@PathVariable Long id,
                                         @AuthenticationPrincipal UserDetails userDetails) {
        Booking booking = bookingService.getBooking(id, userDetails.getUsername());
    
        return new BookingResponseDto(
            booking.getId(),
            booking.getHotel().getName(),
            booking.getCheckInDate().toString(),
            booking.getCheckOutDate().toString()
        );
    }
    

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelBooking(@PathVariable Long id,
                              @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized");
        }
        bookingService.cancelBooking(id, userDetails.getUsername());


        
    }
    
}
