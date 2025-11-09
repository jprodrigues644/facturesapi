package com.okayo.factureapi.repository;
import com.okayo.factureapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Repository

public interface  UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByUsername(String username);
}


