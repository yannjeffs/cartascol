package org.example.etablissementservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import org.example.etablissementservice.utils.Sexe;

import java.time.LocalDate;
import java.util.UUID;

public record EleveRequestDTO(
        @NotBlank @Size(max = 50) String firstName,
        @NotBlank @Size(max = 50) String lastName,
        @Past LocalDate dateNaissance,
        @Size(max = 100) String lieuNaissance,
        Sexe sexe,
        @NotNull UUID idClasse
        ) {
}
