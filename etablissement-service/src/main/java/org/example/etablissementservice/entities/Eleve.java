package org.example.etablissementservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.etablissementservice.utils.Sexe;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
@Table(name = "eleve",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_eleve_ecole_matricule",
                columnNames = {"ecole_id", "matricule"}))
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Eleve {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idEleve;

    @Column(nullable = false, length = 50)
    private String matricule;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(name = "date_naissance", nullable = false)
    private LocalDate dateNaissance;

    @Column(name = "lieu_naissance", nullable = false)
    private String lieuNaissance;

    @Column(name = "sexe")
    @Enumerated(EnumType.STRING)
    private Sexe sexe;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_classe", nullable = false)
    private Classe classe;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_ecole", nullable = false)
    private Ecole ecole;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;
}
