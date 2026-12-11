package org.example.etablissementservice.services.interfaces;

import org.example.etablissementservice.dto.EleveRequestDTO;
import org.example.etablissementservice.dto.EleveResponseDTO;

import java.util.List;
import java.util.UUID;

public interface IEleveService {
    EleveResponseDTO createEleve(EleveRequestDTO request);
    EleveResponseDTO findEleve(UUID idEleve);

    /** Filtre par classe, sinon par école, sinon tous les élèves */
    List<EleveResponseDTO> listAll(UUID idEcole, UUID idClasse);
    EleveResponseDTO updateEleve(UUID idEleve, EleveRequestDTO request);

    void deleteEleve(UUID idEleve);
}
