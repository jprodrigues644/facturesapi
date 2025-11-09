package com.okayo.factureapi.model;

import com.okayo.factureapi.enums.InvoiceStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "invoices")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(nullable = false, unique = true)
    private String  reference ;

    @ManyToOne
    @JoinColumn( name = "clientId", columnDefinition = "uuid", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "userId" , columnDefinition = "uuid", nullable = false)
    private User user ;

    @Column
    private InvoiceStatus status;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal totalHT;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal totalTTC;

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceItem> items = new ArrayList<>();

    @Column(name="invoice_date", nullable = false)
    private LocalDate invoiceDate;

    @Column(name="due_date")
    private LocalDate dueDate;




}
