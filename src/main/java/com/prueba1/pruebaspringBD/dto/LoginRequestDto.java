package com.prueba1.pruebaspringBD.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequestDto {
    @NotBlank
    private String userName;
    @NotBlank
    private String password;

    // Getters y setters
    public String getUsername() { return userName; }
    public void setUsername(String userName) { this.userName = userName; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
