package com.okayo.factureapi.repository;

import com.okayo.factureapi.model.PriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public interface PriceHistoryRepository extends JpaRepository<PriceHistory, UUID> {

    // Find the price at a specific date
    @Query("SELECT p FROM PriceHistory p WHERE p.product.id = :productId " +
            "AND p.startDate <= :date " +
            "AND (p.endDate IS NULL OR p.endDate >= :date)")
    Optional<PriceHistory> findValidPriceAtDate(
            @Param("productId") UUID productId,
            @Param("date") LocalDate date
    );

    // Find the current price
    Optional<PriceHistory> findByProductIdAndEndDateIsNull(UUID productId);
}
