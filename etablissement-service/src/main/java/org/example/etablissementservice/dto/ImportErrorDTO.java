package org.example.etablissementservice.dto;

public record ImportErrorDTO(
        int line,
        String message
) {
}
