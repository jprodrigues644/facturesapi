package com.okayo.factureapi.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public interface ProductTVARateService {
    BigDecimal getProductTVARateAtDate(UUID productId, LocalDate invoiceDate);

    void assignTVARateToProduct(UUID productId, UUID tvaRateId, LocalDate startDate);
    BigDecimal getCurrentProductVATRate(UUID productId);
}
