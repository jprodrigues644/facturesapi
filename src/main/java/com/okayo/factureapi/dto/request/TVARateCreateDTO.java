package com.okayo.factureapi.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TVARateCreateDTO {
    @NotNull(message = "  the rate Cant be Empty est obligatoire")
    @DecimalMin(value = "0.0", message = "Le taux doit être supérieur ou égal à 0")
    @DecimalMax(value = "100.0", message = "Le taux doit être inférieur ou égal à 100")
    private BigDecimal rate;

    @NotBlank(message = "You must enter the TVA discription ")
    @Size(max = 100, message = "The discrtiption shouldn't exced 100 caracters")
    private String description;
}


