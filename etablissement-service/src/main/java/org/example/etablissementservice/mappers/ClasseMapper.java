package org.example.etablissementservice.mappers;

import org.example.etablissementservice.dto.ClasseRequestDTO;
import org.example.etablissementservice.dto.ClasseResponseDTO;
import org.example.etablissementservice.entities.Classe;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClasseMapper {
    @Mapping(source = "ecole.idEcole", target = "idEcole")
    @Mapping(source = "ecole.schoolName", target = "schoolName")
    ClasseResponseDTO toDTO(Classe classe);

    @Mapping(target = "idClasse", ignore = true)
    @Mapping(target = "ecole", ignore = true)
    Classe toEntity(ClasseRequestDTO request);

    List<ClasseResponseDTO> toDTOList(List<Classe> classes);
    List<Classe> toEntityList(List<ClasseRequestDTO> requests);

    @Mapping(target = "idClasse", ignore = true)
    @Mapping(target = "ecole", ignore = true)
    void updateEntity(ClasseRequestDTO request, @MappingTarget Classe classe);
}
