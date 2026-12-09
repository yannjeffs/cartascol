package org.example.etablissementservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Entity
@Builder
@Table(name = "classe",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_classe_ecole_name_school_year",
                columnNames = {"ecole_id", "name", "school_year"}))
@NoArgsConstructor
@AllArgsConstructor
public class Classe {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idClasse;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, length = 30)
    private String level;

    @Column(name = "school_year", nullable = false, length = 20)
    private String schoolYear;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_ecole", nullable = false)
    private Ecole ecole;
}
