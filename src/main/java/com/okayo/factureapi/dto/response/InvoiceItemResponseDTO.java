package com.okayo.factureapi.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class InvoiceItemResponseDTO {
    private UUID invoiceItemId;
    private UUID productId;
    private String name;
    private Integer quantity;
    private BigDecimal priceUHT;
    private BigDecimal tvaRate;
    private BigDecimal totalHT;
    private BigDecimal totalTVA;
    private BigDecimal totalTTC;

}
