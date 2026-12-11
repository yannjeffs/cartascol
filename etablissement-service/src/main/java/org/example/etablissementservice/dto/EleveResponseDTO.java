package org.example.etablissementservice.dto;

import org.example.etablissementservice.utils.Sexe;

import java.time.LocalDate;
import java.util.UUID;

public record EleveResponseDTO(
        UUID idEleve,
        String matricule,
        String firstName,
        String lastName,
        LocalDate dateNaissance,
        String lieuNaissance,
        Sexe sexe,
        UUID idClasse,
        String name,
        UUID idEcole
) {
}
