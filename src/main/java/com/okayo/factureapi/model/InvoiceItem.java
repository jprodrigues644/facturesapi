package com.okayo.factureapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "invoice_items")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class InvoiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "invoiceId", columnDefinition = "uuid", nullable = false)
    private Invoice invoice;


    @ManyToOne
    @JoinColumn(name ="productId" , columnDefinition = "uuid", nullable = false)
    private Product product ;

    @Column(nullable = false)
    private  int quantity ;



    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal priceUHT;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal tvaRate;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal totalHT;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal totalTVA;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal totalTTC;





}
