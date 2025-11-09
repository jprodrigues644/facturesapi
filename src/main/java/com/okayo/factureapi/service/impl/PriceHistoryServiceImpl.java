package com.okayo.factureapi.service.impl;

import com.okayo.factureapi.model.PriceHistory;
import com.okayo.factureapi.model.Product;
import com.okayo.factureapi.repository.PriceHistoryRepository;
import com.okayo.factureapi.repository.ProductRepository;
import com.okayo.factureapi.service.PriceHistoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PriceHistoryServiceImpl implements PriceHistoryService {
    private final  PriceHistoryRepository priceHistoryRepository;
    private final ProductRepository productRepository;


    public BigDecimal getProductPriceAtDate(UUID productId, LocalDate invoiceDate) {

        return priceHistoryRepository.findValidPriceAtDate(productId, invoiceDate)
                .orElseThrow(() -> new RuntimeException("Prix non trouvé"))
                .getPrice();


    }


    @Transactional
    public void updateProductPrice(UUID productId, BigDecimal newPrice, LocalDate startDate) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Désactive l'ancien prix
        PriceHistory currentPrice = priceHistoryRepository.findByProductIdAndEndDateIsNull(productId)
                .orElseThrow(() -> new RuntimeException("Price not found"));
        currentPrice.setEndDate(startDate.minusDays(1));
        priceHistoryRepository.save(currentPrice);

        // Set the new price
        PriceHistory newPriceHistory = new PriceHistory();
        newPriceHistory.setProduct(product);
        newPriceHistory.setPrice(newPrice);
        newPriceHistory.setStartDate(startDate);
        priceHistoryRepository.save(newPriceHistory);
    }

    public BigDecimal getCurrentProductPrice(UUID productId) {
        return priceHistoryRepository.findByProductIdAndEndDateIsNull(productId)
                .orElseThrow(() -> new RuntimeException(" Current Price Not Found"))
                .getPrice();
    }

}
