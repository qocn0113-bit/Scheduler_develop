package com.example.scheduler.user.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import lombok.Getter;

@Getter
public class LoginRequest {

    private String email;
    private String password;
}
