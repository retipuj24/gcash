package com.jupiter.gcash.model;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class SignupForm {
    private String name;
    private String email;
    private String phoneNumber;
    private String pin;
    
}
