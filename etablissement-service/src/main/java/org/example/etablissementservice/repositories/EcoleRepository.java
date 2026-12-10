package org.example.etablissementservice.repositories;

import org.example.etablissementservice.entities.Ecole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EcoleRepository extends JpaRepository<Ecole, UUID> {
    boolean existsByCodeSchool(String codeSchool);
    Ecole findByIdEcole(UUID idEcole);
}
