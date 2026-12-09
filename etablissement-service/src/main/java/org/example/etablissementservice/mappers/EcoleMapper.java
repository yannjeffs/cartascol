package org.example.etablissementservice.mappers;

import org.example.etablissementservice.dto.EcoleRequestDTO;
import org.example.etablissementservice.dto.EcoleResponseDTO;
import org.example.etablissementservice.entities.Ecole;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EcoleMapper {
    EcoleResponseDTO toDTO(Ecole ecole);

    @Mapping(target = "idEcole", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Ecole toEntity(EcoleRequestDTO ecoleRequestDTO);

    @Mapping(target = "idEcole", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntity(EcoleRequestDTO request, @MappingTarget Ecole ecole);

    List<EcoleResponseDTO> toDTOList(List<Ecole> ecoles);
    List<Ecole> toEntityList(List<EcoleRequestDTO> ecoleRequestDTOS);
}
