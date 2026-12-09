package org.example.etablissementservice.services.interfaces;

import org.example.etablissementservice.dto.EcoleRequestDTO;
import org.example.etablissementservice.dto.EcoleResponseDTO;
import org.example.etablissementservice.entities.Ecole;

import java.util.List;
import java.util.UUID;

public interface EcoleServiceInt {
    EcoleResponseDTO save(EcoleRequestDTO request);
    EcoleResponseDTO findSchoolById(UUID idEcole);
    List<EcoleResponseDTO> listAllSchools();
    EcoleResponseDTO updateSchool(UUID idEcole, EcoleRequestDTO request);
    void deleteSchool(UUID idEcole);
    Ecole find(UUID idEcole);
}
