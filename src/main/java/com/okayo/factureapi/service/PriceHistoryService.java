package com.okayo.factureapi.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public interface PriceHistoryService  {
    BigDecimal getProductPriceAtDate(UUID productId, LocalDate invoiceDate);

    void updateProductPrice(UUID productId, BigDecimal newPrice, LocalDate startDate);

    BigDecimal getCurrentProductPrice(UUID productId);

}
