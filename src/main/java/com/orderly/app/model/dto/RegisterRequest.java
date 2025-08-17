package com.orderly.app.model.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
}