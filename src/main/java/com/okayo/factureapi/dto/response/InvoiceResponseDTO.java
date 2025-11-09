package com.okayo.factureapi.dto.response;

import com.okayo.factureapi.enums.InvoiceStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
public class InvoiceResponseDTO {

    private UUID id;
    private String reference;
    private LocalDate invoiceDate;
    private LocalDate dueDate;
    private InvoiceStatus status;

    private UUID clientId;
    private String clientName;
    private List<InvoiceItemResponseDTO> items;
    private BigDecimal totalHT;
    private BigDecimal totalTVA;
    private BigDecimal totalTTC;

}
