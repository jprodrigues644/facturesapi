package com.okayo.factureapi.dto.request;
import com.okayo.factureapi.enums.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;


import lombok.Data;

@Data
public class UserCreateDTO {
    @Email(message = "Enter a valid email")
    @Size(min = 3, max =60 , message = "Email should have Between 3 and 60 caracteres")
    private String username;


    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@$!%*?&])[A-Za-z0-9@$!%*?&]{8,}$",
            message = "Le mot de passe doit contenir au moins 8 caractères, dont une majuscule, une minuscule, un chiffre et un caractère spécial"
    )
    private String password;

    @NotBlank(message = "User Role cant be empty")
    private Role role; // "USER" or "ADMIN"
}
