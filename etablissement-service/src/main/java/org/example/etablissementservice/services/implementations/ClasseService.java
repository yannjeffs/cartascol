package org.example.etablissementservice.services.implementations;

import lombok.RequiredArgsConstructor;
import org.example.etablissementservice.dto.ClasseRequestDTO;
import org.example.etablissementservice.dto.ClasseResponseDTO;
import org.example.etablissementservice.eceptions.ClasseNotFoundException;
import org.example.etablissementservice.eceptions.DuplicatedClasseException;
import org.example.etablissementservice.entities.Classe;
import org.example.etablissementservice.entities.Ecole;
import org.example.etablissementservice.mappers.ClasseMapper;
import org.example.etablissementservice.repositories.ClasseRepository;
import org.example.etablissementservice.repositories.EcoleRepository;
import org.example.etablissementservice.services.interfaces.IClasseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class ClasseService implements IClasseService {
    private final ClasseRepository classeRepository;
    private final EcoleRepository ecoleRepository;
    private final ClasseMapper classeMapper;

    @Override
    public ClasseResponseDTO createClasse(ClasseRequestDTO request) {
        Ecole ecole = ecoleRepository.findById(request.idEcole())
                .orElseThrow(() -> new RuntimeException("Ecole not found"));
        Classe classe = classeMapper.toEntity(request);
        classe.setEcole(ecole);

        return classeMapper.toDTO(classeRepository.save(classe));
    }

    @Override
    @Transactional(readOnly = true)
    public ClasseResponseDTO findClasseById(UUID idClasse) {
        return classeMapper.toDTO(classeRepository.findByIdClasse(idClasse));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClasseResponseDTO> listAllClasses(UUID idEcole) {
        List<Classe> classes = (idEcole == null) ? classeRepository.findAll()
                : classeRepository.findByEcole_IdEcole(idEcole);
        return classeMapper.toDTOList(classes);
    }

    @Override
    public ClasseResponseDTO updateClasse(UUID idClasse, ClasseRequestDTO request) {
        Classe classe = classeRepository.findByIdClasse(idClasse);
        Ecole ecole = ecoleRepository.findByIdEcole(request.idEcole());

        boolean changedIdentity = !classe.getEcole().getIdEcole().equals(request.idEcole())
                || !classe.getName().equals(request.name())
                || !classe.getSchoolYear().equals(request.schoolYear());

        if (changedIdentity)
            verifyUnicity(request.idEcole(), request.name(), request.schoolYear());

        classeMapper.updateEntity(request, classe);
        return classeMapper.toDTO(classeRepository.save(classe));
    }

    @Override
    public void deleteClasse(UUID idClasse) {
        if (classeRepository.existsById(idClasse))
            throw new ClasseNotFoundException("Classe not found");

        classeRepository.deleteById(idClasse);
    }

    private void verifyUnicity(UUID idEcole, String name, String schoolYear) {
        if (classeRepository.existsByEcole_IdEcoleAndNameAndSchoolYear(idEcole, name, schoolYear))
            throw new DuplicatedClasseException(name);
    }
}
