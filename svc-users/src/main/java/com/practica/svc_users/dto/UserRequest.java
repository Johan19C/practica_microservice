package com.practica.svc_users.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data

public class UserRequest {
    @NotBlank(message = "This name is required")
    private String name;
    @NotBlank(message = "This UserName is required")
    private String username;
    @NotBlank(message = "This email is required")
    private String email;

}
