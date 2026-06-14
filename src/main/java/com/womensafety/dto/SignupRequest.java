package com.womensafety.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.Set;

@Data
public class SignupRequest {
    @NotBlank @Size(min = 3, max = 20)
    private String username;
    @NotBlank @Email
    private String email;
    @NotBlank @Size(min = 6, max = 40)
    private String password;
    @NotBlank
    private String phone;
    private Set<String> role;
}
