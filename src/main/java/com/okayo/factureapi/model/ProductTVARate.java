package com.okayo.factureapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "product_tva_rates")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProductTVARate {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "product_id" , nullable = false, columnDefinition = "uuid")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "tva_rate_id", nullable = false, columnDefinition = "uuid")
    private TVARate tvaRate;

    @Column(nullable = false)
    private LocalDate startDate;
    @Column
    private LocalDate endDate;
}
