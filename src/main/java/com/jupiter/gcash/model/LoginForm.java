package com.jupiter.gcash.model;

import lombok.Data;

@Data
public class LoginForm {
    private String emailOrNumInput;
    private String pin;
}
