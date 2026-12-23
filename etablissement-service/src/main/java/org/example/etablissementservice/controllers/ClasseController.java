package org.example.etablissementservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.common.requests.ApiError;
import org.example.etablissementservice.dto.ClasseRequestDTO;
import org.example.etablissementservice.dto.ClasseResponseDTO;
import org.example.etablissementservice.services.interfaces.IClasseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/classes")
@Tag(name = "Classes", description = "Endpoints for managing classes")
public class ClasseController {
    private final IClasseService classeService;

    @Operation(summary = "Création d'une salle classe", description = "Créer une salle de classe et ses éléments")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Salle de classe créée avec succès",
                content = @Content(schema = @Schema(implementation = ClasseResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Données invalides",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "409", description = "La salle de classe existe déjà",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping
    public ResponseEntity<ClasseResponseDTO> create(@Valid @RequestBody ClasseRequestDTO request) {
        ClasseResponseDTO created = classeService.createClasse(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{idClasse}").buildAndExpand(created.idClasse()).toUri();

        return ResponseEntity.created(location).body(created);
    }

    @Operation(summary = "Liste de classes", description = "Lister toutes les salles de classe")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste de toutes les salles de classe",
                content = @Content(schema = @Schema(implementation = ClasseResponseDTO.class)))
    })
    @GetMapping
    public ResponseEntity<List<ClasseResponseDTO>> list(@RequestParam(required = false) UUID idEcole) {
        List<ClasseResponseDTO> classes = classeService.listAllClasses(idEcole);
        return ResponseEntity.ok(classes);
    }

    @Operation(summary = "Trouver une classe", description = "Cherche une salle de classe par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Classe trouvée",
                    content = @Content(schema = @Schema(implementation = ClasseResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Classe introuvable",
                    content = @Content(schema = @Schema(implementation = ApiError.class))),
    })
    @GetMapping("/{idClasse}")
    public ResponseEntity<ClasseResponseDTO> find(@PathVariable UUID idClasse) {
        ClasseResponseDTO classe = classeService.findClasseById(idClasse);
        return ResponseEntity.ok(classe);
    }

    @Operation(summary = "Modification d'une information sur la classe")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Mise à jour effectuée",
                content = @Content(schema = @Schema(implementation = ClasseResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Classe introuvable",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PutMapping("/{idClasse}")
    public ResponseEntity<ClasseResponseDTO> update(@PathVariable UUID idClasse, @Valid @RequestBody ClasseRequestDTO request) {
        ClasseResponseDTO updated = classeService.updateClasse(idClasse, request);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Retirer une classe", description = "Supprimer une salle de classe")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Salle de classe supprimée"),
            @ApiResponse(responseCode = "404", description = "Salle de classe introuvable",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @DeleteMapping("/{idClasse}")
    public ResponseEntity<Void> delete(@PathVariable UUID idClasse) {
        classeService.deleteClasse(idClasse);
        return ResponseEntity.noContent().build();
    }
}
