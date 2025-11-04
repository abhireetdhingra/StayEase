package com.takehome.stayease.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "hotels")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String address;

    private String location;     // ✅ ADD THIS
    private String description;  // ✅ ALREADY ADDED EARLIER

    private int totalRooms;

    private int availableRooms;

    @ManyToOne
    private User manager;

    // --- Constructors ---
    public Hotel() {}

    public Hotel(Long id, String name, String address, String location, String description, int totalRooms, int availableRooms, User manager) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.location = location;
        this.description = description;
        this.totalRooms = totalRooms;
        this.availableRooms = availableRooms;
        this.manager = manager;
    }

    // --- Getters & Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getLocation() { return location; }         // ✅
    public void setLocation(String location) { this.location = location; } // ✅

    public String getDescription() { return description; }   // ✅
    public void setDescription(String description) { this.description = description; } // ✅

    public int getTotalRooms() { return totalRooms; }
    public void setTotalRooms(int totalRooms) { this.totalRooms = totalRooms; }

    public int getAvailableRooms() { return availableRooms; }
    public void setAvailableRooms(int availableRooms) { this.availableRooms = availableRooms; }

    public User getManager() { return manager; }
    public void setManager(User manager) { this.manager = manager; }
}
