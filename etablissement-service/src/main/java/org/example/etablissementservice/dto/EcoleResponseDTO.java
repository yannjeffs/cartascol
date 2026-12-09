package org.example.etablissementservice.dto;

import java.time.Instant;
import java.util.UUID;

public record EcoleResponseDTO(
        UUID idEcole,
        String schoolName,
        String codeSchool,
        String address,
        String ville,
        String phoneNumber,
        String email,
        String logoUrl,
        Instant createdAt
) {
}
