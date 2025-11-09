package com.okayo.factureapi.service.impl;



import com.okayo.factureapi.dto.request.InvoiceCreateDTO;
import com.okayo.factureapi.dto.mapper.InvoiceMapper;
import com.okayo.factureapi.dto.response.InvoiceResponseDTO;
import com.okayo.factureapi.model.Invoice;
import com.okayo.factureapi.model.InvoiceItem;
import com.okayo.factureapi.repository.InvoiceItemRepository;
import com.okayo.factureapi.repository.InvoiceRepository;
import com.okayo.factureapi.repository.ProductTVARateRepository;
import com.okayo.factureapi.service.InvoiceService;
import com.okayo.factureapi.service.PriceHistoryService;
import com.okayo.factureapi.service.ProductTVARateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;


    private final InvoiceItemRepository invoiceItemRepository;


    private final InvoiceMapper invoiceMapper;


    private final PriceHistoryService priceHistoryService;


    private final ProductTVARateService productTVARateService;
    private final ProductTVARateRepository productTVARateRepository;

    public List<com.okayo.factureapi.dto.response.InvoiceResponseDTO> getAllInvoices() {
        return invoiceRepository.findAll()
                .stream()
                .map(invoiceMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public InvoiceResponseDTO getInvoiceById(UUID id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        return invoiceMapper.toResponseDTO(invoice);
    }

    @Transactional
    public InvoiceResponseDTO createInvoice(InvoiceCreateDTO invoiceCreateDTO) {
        Invoice invoice = invoiceMapper.toEntity(invoiceCreateDTO);
        invoice = invoiceRepository.save(invoice);

        LocalDate invoiceDate = invoice.getInvoiceDate();

        for (InvoiceItem item : invoice.getItems()) {
            UUID productId = item.getProduct().getId();

            // Récupère le prix et le taux de TVA valides à la date de la facture
            BigDecimal priceUHT = priceHistoryService.getProductPriceAtDate(productId, invoiceDate);
            BigDecimal tvaRate = productTVARateService.getProductTVARateAtDate(productId, invoiceDate);

            // Calcule les montants
            item.setPriceUHT(priceUHT);
            item.setTvaRate(tvaRate);
            item.setTotalHT(priceUHT.multiply(BigDecimal.valueOf(item.getQuantity())));
            item.setTotalTVA(item.getTotalHT().multiply(BigDecimal.valueOf(100).divide(tvaRate)));
            item.setTotalTTC(item.getTotalHT().add(item.getTotalTVA()));

            // Associe la ligne à la facture et sauvegarde
            item.setInvoice(invoice);
            invoiceItemRepository.save(item);
        }

        return invoiceMapper.toResponseDTO(invoice);
    }

    public List<InvoiceResponseDTO> getInvoicesByClient(UUID clientId) {
        return invoiceRepository.findByClient_Id(clientId)
                .stream()
                .map(invoiceMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<InvoiceResponseDTO> getInvoicesByDateRange(LocalDate startDate, LocalDate endDate) {
        return invoiceRepository.findByInvoiceDateBetween(startDate, endDate)
                .stream()
                .map(invoiceMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}
