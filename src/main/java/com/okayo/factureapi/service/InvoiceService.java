package com.okayo.factureapi.service;

import com.okayo.factureapi.dto.request.InvoiceCreateDTO;
import com.okayo.factureapi.dto.response.InvoiceResponseDTO;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface InvoiceService {

    List<InvoiceResponseDTO> getAllInvoices();

    InvoiceResponseDTO getInvoiceById(UUID id);

    InvoiceResponseDTO createInvoice(InvoiceCreateDTO invoiceCreateDTO);

    List<InvoiceResponseDTO> getInvoicesByClient(UUID clientId);

    List<InvoiceResponseDTO> getInvoicesByDateRange(LocalDate startDate, LocalDate endDate);
}
