package com.okayo.factureapi.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class ProductTVARateCreateDTO {
    @NotNull(message = "L'ID du produit est obligatoire")
    private UUID productId;

    @NotNull(message = " Rate Id is Required ")
    private UUID tvaRateId;

    @NotNull(message = "Start Date must be defined")
    @FutureOrPresent(message = " Start Date Cant Be in the past ")
    private LocalDate startDate;

}
