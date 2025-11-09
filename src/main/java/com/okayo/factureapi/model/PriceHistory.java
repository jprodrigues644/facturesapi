package com.okayo.factureapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "price_history")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class PriceHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne
    @JoinColumn(name  = "product_id" , nullable = false , columnDefinition = "uuid")
    private Product product;

    @Column(nullable = false)
    private BigDecimal price;


    @Column(nullable = false)
    private LocalDate startDate;

    @Column
    private LocalDate endDate;
}
