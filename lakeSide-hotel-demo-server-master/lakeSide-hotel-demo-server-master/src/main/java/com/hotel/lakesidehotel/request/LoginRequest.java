package com.hotel.lakesidehotel.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author Simpson Alfred
 */
@Data
public class LoginRequest {
    @NotBlank
    private String email;
    @NotBlank
    private String password;

    // Manual getter methods to fix compilation errors
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
