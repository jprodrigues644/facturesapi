package com.okayo.factureapi.repository;

import com.okayo.factureapi.enums.InvoiceStatus;
import com.okayo.factureapi.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice , UUID> {

        // =========================
        // Global Methodes
        // =========================

        // Récupérer une facture par sa référence
        Invoice findByReference(String reference);

        // Factures par statut (ex: PAID, DRAFT, OVERDUE…)

        List<Invoice> findByStatus(InvoiceStatus status);

        // Factures en retard (toutes factures dont dueDate < today et statut = OVERDUE)
        List<Invoice> findByStatusAndDueDateBefore(InvoiceStatus status, LocalDate date);

        // Factures entre deux dates (utile pour reporting mensuel/annuel)
        List<Invoice> findByInvoiceDateBetween(LocalDate startDate, LocalDate endDate);


        // =========================
        // 🔹 User Methodes
        // =========================

        // Factures créées par un utilisateur donné
        List<Invoice> findByUser_Id(UUID userId);

        // Factures d’un utilisateur par statut
        List<Invoice> findByUser_IdAndStatus(UUID userId, InvoiceStatus status);

        // Factures en retard d’un utilisateur
        List<Invoice> findByUser_IdAndStatusAndDueDateBefore(UUID userId, InvoiceStatus status, LocalDate date);


        // =========================
        // 🔹 Client Methodes
        // =========================

        // Factures d’un client
        List<Invoice> findByClient_Id(UUID clientId);

        // Factures d’un client par statut
        List<Invoice> findByClient_IdAndStatus(UUID clientId, InvoiceStatus status);

        // Factures impayées (Pending + Overdue) d’un client
        List<Invoice> findByClient_IdAndStatusIn(UUID clientId, List<InvoiceStatus> statuses);

        // Factures en retard d’un client
        List<Invoice> findByClient_IdAndStatusAndDueDateBefore(UUID clientId, InvoiceStatus status, LocalDate date);
    }


