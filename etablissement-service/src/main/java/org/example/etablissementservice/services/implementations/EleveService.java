package org.example.etablissementservice.services.implementations;

import lombok.RequiredArgsConstructor;
import org.example.etablissementservice.dto.EleveRequestDTO;
import org.example.etablissementservice.dto.EleveResponseDTO;
import org.example.etablissementservice.eceptions.ClasseNotFoundException;
import org.example.etablissementservice.eceptions.EleveNotFoundException;
import org.example.etablissementservice.entities.Classe;
import org.example.etablissementservice.entities.Eleve;
import org.example.etablissementservice.mappers.EleveMapper;
import org.example.etablissementservice.repositories.ClasseRepository;
import org.example.etablissementservice.repositories.EleveRepository;
import org.example.etablissementservice.services.interfaces.IEleveService;
import org.example.etablissementservice.utils.MatriculeGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class EleveService implements IEleveService {
    private final EleveRepository eleveRepository;
    private final EleveMapper eleveMapper;
    private final ClasseRepository classeRepository;
    private final MatriculeGenerator matriculeGenerator;

    @Override
    public EleveResponseDTO createEleve(EleveRequestDTO request) {
        Classe classe = classeRepository.findByIdClasse(request.idClasse());
        Eleve eleve = eleveMapper.toEntity(request);
        eleve.setClasse(classe);
        eleve.setEcole(classe.getEcole());
        UUID ecoleId = classe.getEcole().getIdEcole();
        eleve.setMatricule(matriculeGenerator.generate(classe.getEcole(), classe,
                m -> eleveRepository.existsByEcoleIdEcoleAndMatricule(ecoleId, m)));
        return eleveMapper.toDTO(eleveRepository.save(eleve));
    }

    @Override
    @Transactional(readOnly = true)
    public EleveResponseDTO findEleve(UUID idEleve) {
        return eleveMapper.toDTO(eleveRepository.findByIdEleve(idEleve));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EleveResponseDTO> listAll(UUID idEcole, UUID idClasse) {
        List<Eleve> eleves;
        if (idClasse != null)
            eleves = eleveRepository.findByClasseIdClasse(idClasse);
        else if (idEcole != null)
            eleves = eleveRepository.findByEcoleIdEcole(idEcole);
        else
            eleves = eleveRepository.findAll();
        return eleveMapper.toDTOList(eleves);
    }

    @Override
    public EleveResponseDTO updateEleve(UUID idEleve, EleveRequestDTO request) {
        Eleve eleve = eleveRepository.findByIdEleve(idEleve);
        Classe classe = classeRepository.findByIdClasse(request.idClasse());

        boolean changedSchool = !eleve.getEcole().getIdEcole().equals(classe.getEcole().getIdEcole());

        eleveMapper.updateEntity(request, eleve);
        eleve.setClasse(classe);
        eleve.setEcole(classe.getEcole());
        if (changedSchool)
            eleve.setMatricule(generateMatricule(classe));
        return null;
    }

    @Override
    public void deleteEleve(UUID idEleve) {
        if (!eleveRepository.existsById(idEleve))
            throw new EleveNotFoundException(idEleve);
        eleveRepository.deleteById(idEleve);
    }

    private String generateMatricule(Classe classe) {
        UUID ecoleId = classe.getEcole().getIdEcole();
        return matriculeGenerator.generate(classe.getEcole(), classe,
                m -> eleveRepository.existsByEcoleIdEcoleAndMatricule(ecoleId, m));
    }

    private Classe findClasse(UUID idClasse) {
        return classeRepository.findById(idClasse)
                .orElseThrow(() -> new ClasseNotFoundException(idClasse));
    }

    private Eleve find(UUID idEleve) {
        return eleveRepository.findById(idEleve)
                .orElseThrow(() -> new EleveNotFoundException(idEleve));
    }
}
