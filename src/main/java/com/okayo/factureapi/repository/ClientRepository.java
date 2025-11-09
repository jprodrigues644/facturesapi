package com.okayo.factureapi.repository;

import com.okayo.factureapi.model.Client;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {
    List<Client> findByNomContainingIgnoreCase(String nom);
    Optional<Client> findByClientCodeIgnoreCase(String clientCode);

}
