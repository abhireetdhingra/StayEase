package com.takehome.stayease.dto;
import jakarta.validation.constraints.*;

public class HotelRequestDto {

    @NotBlank
    private String name;

    @NotBlank
    private String location;

    private String description;

    @Min(1)
    private int totalRooms;

    @Min(0)
    private int availableRooms;

    private Long managerId; // ✅ ADDED

    public HotelRequestDto() {}

    public HotelRequestDto(String name, String location, String description, int totalRooms, int availableRooms, Long managerId) {
        this.name = name;
        this.location = location;
        this.description = description;
        this.totalRooms = totalRooms;
        this.availableRooms = availableRooms;
        this.managerId = managerId;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getTotalRooms() { return totalRooms; }
    public void setTotalRooms(int totalRooms) { this.totalRooms = totalRooms; }

    public int getAvailableRooms() { return availableRooms; }
    public void setAvailableRooms(int availableRooms) { this.availableRooms = availableRooms; }

    public Long getManagerId() { return managerId; } // ✅ GETTER
    public void setManagerId(Long managerId) { this.managerId = managerId; } // ✅ SETTER
}
