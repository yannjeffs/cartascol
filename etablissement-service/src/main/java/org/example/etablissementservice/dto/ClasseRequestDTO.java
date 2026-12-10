package org.example.etablissementservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record ClasseRequestDTO(
        @NotBlank @Size(max = 50) String name,
        @Size(max = 30) String level,
        @NotBlank @Size(max = 20) String schoolYear,
        @NotNull UUID idEcole
) {
}
