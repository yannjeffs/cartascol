package org.example.etablissementservice.repositories;

import org.example.etablissementservice.entities.Classe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ClasseRepository extends JpaRepository<Classe, UUID> {
    List<Classe> findByEcole_IdEcole(UUID idEcole);
    Classe findByIdClasse(UUID idClasse);
    boolean existsByEcole_IdEcoleAndNameAndSchoolYear(UUID idEcole, String name, String schoolYear);
}
