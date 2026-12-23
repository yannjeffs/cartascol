package org.example.etablissementservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.etablissementservice.dto.EcoleRequestDTO;
import org.example.etablissementservice.dto.EcoleResponseDTO;
import org.example.etablissementservice.services.implementations.EcoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/schools")
@Tag(name = "Schools", description = "Endpoints for managing schools")
public class EcoleController {
    private final EcoleService ecoleService;

    @Operation(summary = "Création d'une école", description = "Créer une école")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "École créée avec succès",
                    content = @Content(schema = @Schema(implementation = EcoleResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "409", description = "Cette école existe déjà")
    })
    @PostMapping
    public ResponseEntity<EcoleResponseDTO> create(@Valid @RequestBody EcoleRequestDTO request) {
        try {
            EcoleResponseDTO created = ecoleService.save(request);
            URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{idEcole}")
                    .buildAndExpand(created.idEcole())
                    .toUri();
            return ResponseEntity.created(location).body(created);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Liste des écoles", description = "Lister toutes les écoles")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des écoles",
                    content = @Content(schema = @Schema(implementation = EcoleResponseDTO.class)))
    })
    @GetMapping
    public ResponseEntity<List<EcoleResponseDTO>> findAllSchools() {
        return ResponseEntity.ok().body(ecoleService.listAllSchools());
    }

    @Operation(summary = "Trouver une école", description = "Chercher une école par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "École trouvée",
                    content = @Content(schema = @Schema(implementation = EcoleResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "École introuvable")
    })
    @GetMapping("/{idEcole}")
    public ResponseEntity<EcoleResponseDTO> findSchoolById(@PathVariable UUID idEcole) {
        try {
            return ResponseEntity.ok().body(ecoleService.findSchoolById(idEcole));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Modification d'une école", description = "Mettre à jour les informations d'une école")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "École mise à jour",
                    content = @Content(schema = @Schema(implementation = EcoleResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "École introuvable")
    })
    @PutMapping("/{idEcole}")
    public ResponseEntity<EcoleResponseDTO> update(@PathVariable UUID idEcole, @Valid @RequestBody EcoleRequestDTO request) {
        try {
            EcoleResponseDTO updated = ecoleService.updateSchool(idEcole, request);
            return ResponseEntity.ok().body(updated);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Supprimer une école", description = "Supprimer une école par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "École supprimée"),
            @ApiResponse(responseCode = "404", description = "École introuvable")
    })
    @DeleteMapping("/{idEcole}")
    public ResponseEntity<Void> delete(@PathVariable UUID idEcole) {
        try {
            ecoleService.deleteSchool(idEcole);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();

        }
    }
}
