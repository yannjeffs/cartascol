package org.example.etablissementservice.dto;

import java.util.UUID;

public record ClasseResponseDTO(
        UUID idClasse,
        String name,
        String level,
        String schoolYear,
        UUID idEcole,
        String schoolName
) {
}
