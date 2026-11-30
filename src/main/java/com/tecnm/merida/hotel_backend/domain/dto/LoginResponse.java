// LoginResponse.java
package com.tecnm.merida.hotel_backend.domain.dto;

public class LoginResponse {
    private String token;

    public LoginResponse(String token) { this.token = token; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}
