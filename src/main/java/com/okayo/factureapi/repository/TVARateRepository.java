package com.okayo.factureapi.repository;

import com.okayo.factureapi.model.TVARate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TVARateRepository extends JpaRepository<TVARate, UUID > {
    Optional<TVARate> findByDescription(String description);
}
