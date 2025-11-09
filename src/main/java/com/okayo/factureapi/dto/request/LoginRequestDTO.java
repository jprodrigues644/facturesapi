package com.okayo.factureapi.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequestDTO {

    @Email(message = "Enter a valid email")
    @NotBlank(message = "Username Cant Be Empty")
    private String username;

    @NotBlank(message = "PassWord is Required")
    private String password;

}
