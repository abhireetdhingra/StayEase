package com.takehome.stayease.dto;
import jakarta.validation.constraints.*;

public class UserRegisterRequestDto {

    @Email
    @NotBlank
    private String email;

    @NotBlank
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Pattern(regexp = ".*[A-Z].*", message = "Must contain uppercase")
    @Pattern(regexp = ".*\\d.*", message = "Must contain number")
    @Pattern(regexp = ".*[!@#$%^&*()].*", message = "Must contain special character")
    private String password;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    private String role;

    public UserRegisterRequestDto() {}

    public UserRegisterRequestDto(String email, String password, String firstName, String lastName, String role) {
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
