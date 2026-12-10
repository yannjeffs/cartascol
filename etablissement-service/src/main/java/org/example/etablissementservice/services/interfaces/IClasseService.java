package org.example.etablissementservice.services.interfaces;

import org.example.etablissementservice.dto.ClasseRequestDTO;
import org.example.etablissementservice.dto.ClasseResponseDTO;

import java.util.List;
import java.util.UUID;

public interface IClasseService {
    ClasseResponseDTO createClasse(ClasseRequestDTO request);
    ClasseResponseDTO findClasseById(UUID idClasse);

    /** Toutes les classes, ou celles d'une école, si idEcole est renseignée */
    List<ClasseResponseDTO> listAllClasses(UUID idEcole);
    ClasseResponseDTO updateClasse(UUID idClasse, ClasseRequestDTO request);
    void deleteClasse(UUID idClasse);
}
