package com.okayo.factureapi.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class InvoiceItemCreateDTO {

    @NotNull(message = "We must have à product ID")
    private UUID productId;

    @NotNull(message = " the quantity is required")
    @Min(value = 1, message = "Quantity should be at least 1")
    private int quantity;

}
