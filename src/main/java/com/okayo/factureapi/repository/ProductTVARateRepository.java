package com.okayo.factureapi.repository;

import com.okayo.factureapi.model.ProductTVARate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public interface ProductTVARateRepository extends JpaRepository<ProductTVARate, UUID> {


    // Find the Rate at a specific date
    @Query("SELECT r FROM ProductTVARate r " +
            "WHERE r.product.id = :productId " +
            "AND r.startDate <= :date " +
            "AND (r.endDate IS NULL OR r.endDate >= :date)")
    Optional<ProductTVARate> findRateAtDate(
            @Param("productId") UUID productId,
            @Param("date") LocalDate date
    );

    // Find the current Rate
    Optional<ProductTVARate> findByProductIdAndEndDateIsNull(UUID productId);

}

