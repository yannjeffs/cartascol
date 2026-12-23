package org.example.etablissementservice.services.implementations;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.example.etablissementservice.dto.EleveRequestDTO;
import org.example.etablissementservice.dto.EleveResponseDTO;
import org.example.etablissementservice.dto.ImportErrorDTO;
import org.example.etablissementservice.dto.ImportReportDTO;
import org.example.etablissementservice.eceptions.ClasseNotFoundException;
import org.example.etablissementservice.eceptions.FileImportException;
import org.example.etablissementservice.events.ImportedElevesEvent;
import org.example.etablissementservice.events.ImportedElevesPublisher;
import org.example.etablissementservice.repositories.ClasseRepository;
import org.example.etablissementservice.services.interfaces.IEleveImportService;
import org.example.etablissementservice.services.interfaces.IEleveService;
import org.example.etablissementservice.utils.Sexe;
import org.example.etablissementservice.utils.files.EleveFileParser;
import org.example.etablissementservice.utils.files.HeadUtils;
import org.example.etablissementservice.utils.files.LineImport;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Volontairement SANS @Transactional : chaque ligne est enregistrée dans sa propre
 * transaction (celle de IEleveService), donc une ligne en erreur n'annule pas les autres.
 */
@Service
@RequiredArgsConstructor
public class EleveImportService implements IEleveImportService {
    private static final List<DateTimeFormatter> FORMATS_DATE = List.of(
            DateTimeFormatter.ISO_LOCAL_DATE,
            DateTimeFormatter.ofPattern("dd/MM/yyyy")
    );
    private final List<EleveFileParser> parsers;
    private final IEleveService eleveService;
    private final ClasseRepository classeRepository;
    private final Validator validator;
    private final ImportedElevesPublisher publisher;

    @Override
    public ImportReportDTO importFile(MultipartFile fichier, UUID idClasse) {
        if (fichier == null || fichier.isEmpty()) {
            throw new FileImportException("Aucun fichier fourni");
        }
        if (!classeRepository.existsById(idClasse)) {
            throw new ClasseNotFoundException(idClasse);
        }

        String nomFichier = Objects.requireNonNullElse(fichier.getOriginalFilename(), "");
        EleveFileParser parser = parsers.stream()
                .filter(p -> p.supported(nomFichier))
                .findFirst()
                .orElseThrow(() -> new FileImportException(
                        "Format non supporté : utilisez un fichier .csv ou .xlsx"));

        List<LineImport> lignes = read(parser, fichier);
        verifyColumn(lignes);

        List<ImportErrorDTO> erreurs = new ArrayList<>();
        List<UUID> idEleves = new ArrayList<>();
        UUID idEcole = null;

        for (LineImport ligne : lignes) {
            try {
                EleveRequestDTO dto = build(ligne, idClasse);
                String violations = validator.validate(dto).stream()
                        .map(this::format)
                        .sorted()
                        .collect(Collectors.joining(" ; "));
                if (!violations.isEmpty()) {
                    erreurs.add(new ImportErrorDTO(ligne.number(), violations));
                    continue;
                }
                EleveResponseDTO cree = eleveService.createEleve(dto);
                idEleves.add(cree.idEleve());
                idEcole = cree.idEcole();
            } catch (RuntimeException e) {
                erreurs.add(new ImportErrorDTO(ligne.number(), messageFrom(e)));
            }
        }

        ImportReportDTO report = new ImportReportDTO(
                lignes.size(), idEleves.size(), erreurs.size(), erreurs);

        if (!idEleves.isEmpty()) {
            publisher.publish(new ImportedElevesEvent(
                    UUID.randomUUID(), idEcole, idClasse,
                    report.totalLines(), report.importedLines(), report.linesWithError(),
                    Instant.now(), idEleves));
        }
        return report;
    }

    private List<LineImport> read(EleveFileParser parser, MultipartFile file) {
        try {
            return parser.read(file.getInputStream());
        } catch (FileImportException e) {
            throw  e;
        } catch (IOException | RuntimeException e) {
            throw new FileImportException("Fichier illisible ou mal formé : " + e.getMessage());
        }
    }

    private void verifyColumn(List<LineImport> lines) {
        if (lines.isEmpty())
            throw new FileImportException("Le fichier ne contient aucune ligne de données");
        Set<String> columns = lines.get(0).values().keySet();
        List<String> missings = new ArrayList<>();
        if (!columns.contains("nom"))
            missings.add("nom");
        if (!columns.contains("prenom"))
            missings.add("prenom");
        if (!missings.isEmpty())
            throw new FileImportException("Colonnes obligatoires manquantes : " + String.join(", ", missings));
    }

    private EleveRequestDTO build(LineImport line, UUID idClasse) {
        String nom = value(line, "name");
        String prenom = value(line, "prenom", "prenoms");
        LocalDate date = parseDate(value(line, "datenaissance", "datedenaissance"));
        String lieu = value(line, "lieunaissance", "lieudenaissance");
        Sexe sexe = sexeParser(value(line, "sexe", "genre"));

        return new EleveRequestDTO(prenom, nom, date, lieu, sexe, idClasse);
    }

    private String value(LineImport line, String... keys) {
        for (String key : keys) {
            String v = line.values().get(key);
            if (v != null && !v.isBlank())
                return v;
        }

        return "";
    }

    private LocalDate parseDate(String text) {
        if (text.isBlank()) {
            return null;
        }
        for (DateTimeFormatter format : FORMATS_DATE) {
            try {
                return LocalDate.parse(text, format);
            } catch (DateTimeParseException ignored) {
                // essaie le format suivant
            }
        }
        throw new IllegalArgumentException(
                "Date de naissance invalide : '" + text + "' (formats acceptés : aaaa-mm-jj ou jj/mm/aaaa)");
    }

    private Sexe sexeParser(String text) {
        return switch (HeadUtils.normalizer(text)) {
            case "" -> null;
            case "m", "h", "masculin", "homme" -> Sexe.MASCULIN;
            case "f", "feminin", "femme" -> Sexe.FEMININ;
            default -> throw new IllegalArgumentException(
                    "Sexe invalide : '" + text + "' (valeurs acceptées : M, F, Masculin, Féminin)"
            );
        };
    }

    private String format(ConstraintViolation<EleveRequestDTO> v) {
        return v.getPropertyPath() + " : " + v.getMessage();
    }

    private String messageFrom(RuntimeException e) {
        return e.getMessage() != null ? e.getMessage() : "Erreur inattendue";
    }
}
