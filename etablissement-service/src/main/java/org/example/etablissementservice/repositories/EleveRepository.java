package org.example.etablissementservice.repositories;

import org.example.etablissementservice.entities.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EleveRepository extends JpaRepository<Eleve, UUID> {
}
