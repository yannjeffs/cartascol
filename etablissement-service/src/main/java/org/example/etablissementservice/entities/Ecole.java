package org.example.etablissementservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Data
@Entity
@Builder
@NoArgsConstructor
@Table(name = "ecole")
@AllArgsConstructor
public class Ecole {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idEcole;

    @Column(nullable = false, unique = true)
    private String schoolName;

    @Column(nullable = false, length = 50, unique = true)
    private String codeSchool;

    private String address;

    private String ville;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true, length = 15)
    private String phoneNumber;

    /**
     * URL du logo de l'école
     */
    @Column(nullable = false, unique = true)
    private String logoUrl;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;
}
