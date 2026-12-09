package org.example.etablissementservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EcoleRequestDTO(
        @NotBlank @Size(max = 100) String schoolName,
        @NotBlank @Size(max = 100) String codeSchool,
        @Size(max = 255) String address,
        @Size(max = 50) String ville,
        @Size(max = 20) String phoneNumber,
        @Email @Size(max = 255) String email,
        @Size(max = 255) String logoUrl
) {
}
