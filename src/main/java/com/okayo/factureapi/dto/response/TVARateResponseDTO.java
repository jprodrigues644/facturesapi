package com.okayo.factureapi.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class TVARateResponseDTO {
    private UUID id;
    private BigDecimal rate;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
}