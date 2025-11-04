package com.takehome.stayease.dto;

import jakarta.validation.constraints.*;

public class BookingRequestDto {

    @NotBlank
    private String checkInDate;

    @NotBlank
    private String checkOutDate;

    public BookingRequestDto() {}

    public BookingRequestDto(String checkInDate, String checkOutDate) {
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public String getCheckInDate() { return checkInDate; }
    public void setCheckInDate(String checkInDate) { this.checkInDate = checkInDate; }

    public String getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(String checkOutDate) { this.checkOutDate = checkOutDate; }
}
