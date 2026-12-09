package org.example.etablissementservice.services.implementations;

import lombok.RequiredArgsConstructor;
import org.example.etablissementservice.dto.EcoleRequestDTO;
import org.example.etablissementservice.dto.EcoleResponseDTO;
import org.example.etablissementservice.eceptions.DuplicatedSchoolCodeException;
import org.example.etablissementservice.eceptions.SchoolNotFoundException;
import org.example.etablissementservice.entities.Ecole;
import org.example.etablissementservice.mappers.EcoleMapper;
import org.example.etablissementservice.repositories.EcoleRepository;
import org.example.etablissementservice.services.interfaces.EcoleServiceInt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class EcoleService implements EcoleServiceInt {
    private final EcoleRepository ecoleRepository;
    private final EcoleMapper ecoleMapper;

    @Override
    public EcoleResponseDTO save(EcoleRequestDTO request) {
        if (ecoleRepository.existsByCodeSchool(request.codeSchool()))
            throw new DuplicatedSchoolCodeException("School code already exists: " + request.codeSchool());

        Ecole ecole = ecoleMapper.toEntity(request);
        Ecole result = ecoleRepository.save(ecole);
        return ecoleMapper.toDTO(result);
    }

    @Override
    @Transactional(readOnly = true)
    public EcoleResponseDTO findSchoolById(UUID idEcole) {
        Ecole ecole = ecoleRepository.findById(idEcole)
                .orElseThrow(() -> new SchoolNotFoundException("School not found with id: " + idEcole));
        return ecoleMapper.toDTO(ecole);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EcoleResponseDTO> listAllSchools() {
        return ecoleMapper.toDTOList(ecoleRepository.findAll());
    }

    @Override
    public EcoleResponseDTO updateSchool(UUID idEcole, EcoleRequestDTO request) {
        Ecole ecole = ecoleRepository.findById(idEcole)
                .orElseThrow(() -> new SchoolNotFoundException("School not found with id: " + idEcole));
        if (ecoleRepository.existsByCodeSchool(request.codeSchool()))
            throw new DuplicatedSchoolCodeException("School code already exists: " + request.codeSchool());

        ecoleMapper.updateEntity(request, ecole);
        Ecole result = ecoleRepository.save(ecole);
        return ecoleMapper.toDTO(result);
    }

    @Override
    public void deleteSchool(UUID idEcole) {
        Ecole ecole = ecoleRepository.findById(idEcole)
                .orElseThrow(() -> new SchoolNotFoundException("School not found with id: " + idEcole));
        ecoleRepository.delete(ecole);
    }

    @Override
    public Ecole find(UUID idEcole) {
        return ecoleRepository.findById(idEcole)
                .orElseThrow(() -> new SchoolNotFoundException("School not found with id: " + idEcole));
    }
}
