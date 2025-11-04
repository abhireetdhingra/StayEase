package com.takehome.stayease.controller;

import com.takehome.stayease.dto.HotelRequestDto;
import com.takehome.stayease.entity.Hotel;
import com.takehome.stayease.entity.Role;
import com.takehome.stayease.entity.User;
import com.takehome.stayease.repo.UserRepository;
import com.takehome.stayease.service.HotelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    private final HotelService service;
    private final UserRepository userRepo;

    public HotelController(HotelService service, UserRepository userRepo) {
        this.service = service;
        this.userRepo = userRepo;
    }

    @PostMapping
    public Hotel createHotel(@RequestBody HotelRequestDto dto, Principal principal) {
        User user = userRepo.findByEmail(principal.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized"));

        if (user.getRole() != Role.ADMIN) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Only admin can create hotel");
        }

        // ✅ If managerId is missing, assign the first HOTEL_MANAGER found
        if (dto.getManagerId() == null) {
            userRepo.findAll().stream()
                    .filter(u -> u.getRole() == Role.HOTEL_MANAGER)
                    .findFirst()
                    .ifPresent(manager -> dto.setManagerId(manager.getId()));
        }

        return service.createHotel(dto);
    }

    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels() {
        return ResponseEntity.ok(service.getAllHotels());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Hotel> updateHotel(@PathVariable Long id, @RequestBody HotelRequestDto dto, Principal principal) {
        User user = userRepo.findByEmail(principal.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized"));

        if (user.getRole() != Role.HOTEL_MANAGER) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Only hotel manager can update hotel");
        }

        return ResponseEntity.ok(service.updateHotel(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotel(@PathVariable Long id, Principal principal) {
        User user = userRepo.findByEmail(principal.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized"));

        if (user.getRole() != Role.ADMIN) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Only admin can delete hotel");
        }

        service.deleteHotel(id);
        return ResponseEntity.noContent().build();
    }
}