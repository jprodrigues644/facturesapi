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
@Table(name = "tva_rates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TVARate {
        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        @Column(columnDefinition = "uuid")
        private UUID id;

        @Column(nullable = false, precision = 5 , scale = 4)
        private BigDecimal rate;

        @Column(nullable = false)
        private String description;

        @Column(nullable = false)
        private LocalDate startDate;
        @Column
        private LocalDate endDate;
    }

