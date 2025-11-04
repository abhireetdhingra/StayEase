package com.takehome.stayease.dto;


public class AuthResponseDto {
    private String token;
    private String role;

    public AuthResponseDto() {}

    // ✅ Old single-arg constructor (used by AuthService)
    public AuthResponseDto(String token) {
        this.token = token;
    }

    // ✅ New two-arg constructor (used by tests or if role needs to be sent too)
    public AuthResponseDto(String token, String role) {
        this.token = token;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
