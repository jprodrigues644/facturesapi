package com.okayo.factureapi.repository;

import com.okayo.factureapi.model.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface ProductRepository extends JpaRepository <Product, UUID> {

    // Not Case Sensitive Query
        List<Product> findByNameContainingIgnoreCase(String name);

        // With Limit of Results

        @Query("SELECT p FROM Product p " +
                "WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :query, '%'))")
        List<Product> searchLimited(@Param("query") String query, Pageable pageable);
    }

