package org.example.etablissementservice.mappers;

import org.example.etablissementservice.dto.EleveRequestDTO;
import org.example.etablissementservice.dto.EleveResponseDTO;
import org.example.etablissementservice.entities.Eleve;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EleveMapper {
    @Mapping(source = "classe.name", target = "name")
    @Mapping(source = "ecole.idEcole", target = "idEcole")
    @Mapping(source = "classe.idClasse", target = "idClasse")
    EleveResponseDTO toDTO(Eleve eleve);

    @Mapping(target = "ecole", ignore = true)
    @Mapping(target = "classe", ignore = true)
    @Mapping(target = "idEleve", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "matricule", ignore = true)
    Eleve toEntity(EleveRequestDTO request);

    @Mapping(target = "ecole", ignore = true)
    @Mapping(target = "classe", ignore = true)
    @Mapping(target = "idEleve", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "matricule", ignore = true)
    void updateEntity(EleveRequestDTO request, @MappingTarget Eleve eleve);

    List<EleveResponseDTO> toDTOList(List<Eleve> eleves);
    List<Eleve> toEntityList(List<EleveRequestDTO> requests);
}
