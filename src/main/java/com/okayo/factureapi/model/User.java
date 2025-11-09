package com.okayo.factureapi.model;


import com.okayo.factureapi.enums.Role;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User {

    public User(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role; }
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(nullable = false , unique = true)
    private String username ;

    @Column(nullable = false , unique = true)
    private String password ;

    @Enumerated(EnumType.STRING)
    @Column( nullable = false)
    private Role role;
}
