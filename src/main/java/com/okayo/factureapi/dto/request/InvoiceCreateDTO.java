package com.okayo.factureapi.dto.request;

import com.okayo.factureapi.enums.InvoiceStatus;
import com.okayo.factureapi.model.Client;
import com.okayo.factureapi.model.InvoiceItem;
import com.okayo.factureapi.model.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.aspectj.bridge.IMessage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
public class InvoiceCreateDTO {

    /*
    @NotBlank(message = "")
    private String  reference ; We grabe the User Id from the session*/


    @NotNull(message = "La date de facturation est obligatoire")
    @FutureOrPresent(message = "La date de facturation ne peut pas être dans le passé")
    private LocalDate invoiceDate;

    @NotNull(message = "Due date is required")
    @Future(message = "La date d'échéance doit être dans le futur")
    private LocalDate dueDate;

    @NotNull(message = "L'ID du client est obligatoire")
    private UUID clientId;

    @NotEmpty(message = "La facture doit contenir au moins une ligne")
    private List<InvoiceItemCreateDTO> items;
}

