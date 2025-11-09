package com.okayo.factureapi.service.impl;

import com.okayo.factureapi.model.Product;
import com.okayo.factureapi.model.ProductTVARate;
import com.okayo.factureapi.model.TVARate;
import com.okayo.factureapi.repository.ProductRepository;
import com.okayo.factureapi.repository.ProductTVARateRepository;
import com.okayo.factureapi.repository.TVARateRepository;
import com.okayo.factureapi.service.ProductTVARateService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductTVARateServiceImpl implements ProductTVARateService {

    private  final   ProductTVARateRepository productTVARateRepository;
    private final ProductRepository productRepository;
    private final TVARateRepository tvaRateRepository;


    public BigDecimal getProductTVARateAtDate(UUID productId, LocalDate invoiceDate) {
        return productTVARateRepository.findRateAtDate(productId, invoiceDate)
                .orElseThrow(() -> new RuntimeException("Tva Rate not Found"))
                .getTvaRate()
                .getRate();    }

    @Transactional
    public void assignTVARateToProduct(UUID productId, UUID tvaRateId, LocalDate startDate) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));

        TVARate tvaRate = tvaRateRepository.findById(tvaRateId)
                .orElseThrow(() -> new RuntimeException("TVA rate Not Found"));

        // Désactive l'ancien taux de TVA
        ProductTVARate currentVATRate = productTVARateRepository.findByProductIdAndEndDateIsNull(productId)
                .orElse(null);

        if (currentVATRate != null) {
            currentVATRate.setEndDate(startDate.minusDays(1));
            productTVARateRepository.save(currentVATRate);
        }

        // Ajoute le nouveau taux de TVA
        ProductTVARate newProductTVARate = new ProductTVARate();
        newProductTVARate.setProduct(product);
        newProductTVARate.setTvaRate(tvaRate);
        newProductTVARate.setStartDate(startDate);
        productTVARateRepository.save(newProductTVARate);

    }

    public BigDecimal getCurrentProductVATRate(UUID productId) {
        return productTVARateRepository.findByProductIdAndEndDateIsNull(productId)
                .orElseThrow(() -> new RuntimeException("Current TVA RAte Not Found "))
                .getTvaRate().getRate();
    }



}
