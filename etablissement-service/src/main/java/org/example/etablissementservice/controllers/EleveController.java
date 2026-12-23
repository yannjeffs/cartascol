package org.example.etablissementservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.etablissementservice.dto.EleveRequestDTO;
import org.example.etablissementservice.dto.EleveResponseDTO;
import org.example.etablissementservice.services.interfaces.IEleveService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/eleves")
@Tag(name = "Eleves", description = "Endpoints for managing students")
public class EleveController {
    private final IEleveService eleveService;

    @Operation(summary = "Création d'un élève", description = "Créer un élève")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Élève créé avec succès",
                    content = @Content(schema = @Schema(implementation = EleveResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    public ResponseEntity<EleveResponseDTO> create(@Valid @RequestBody EleveRequestDTO request) {
        try {
            EleveResponseDTO created = eleveService.createEleve(request);
            URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                    .path("/{idEleve}").buildAndExpand(created.idEleve()).toUri();
            return ResponseEntity.created(location).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @Operation(summary = "Liste des élèves", description = "Lister tous les élèves, éventuellement filtrés par école ou classe")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des élèves",
                    content = @Content(schema = @Schema(implementation = EleveResponseDTO.class)))
    })
    @GetMapping
    public ResponseEntity<List<EleveResponseDTO>> list(@RequestParam(required = false) UUID idEcole,
                                                       @RequestParam(required = false) UUID idClasse) {
        return ResponseEntity.ok(eleveService.listAll(idEcole, idClasse));
    }

    @Operation(summary = "Trouver un élève", description = "Chercher un élève par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Élève trouvé",
                    content = @Content(schema = @Schema(implementation = EleveResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Élève introuvable")
    })
    @GetMapping("/{idEleve}")
    public ResponseEntity<EleveResponseDTO> find(@PathVariable UUID idEleve) {
        try {
            EleveResponseDTO eleve = eleveService.findEleve(idEleve);
            return ResponseEntity.ok(eleve);
        } catch (Exception e) {
            return  ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Modification d'un élève", description = "Mettre à jour les informations d'un élève")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Élève mis à jour",
                    content = @Content(schema = @Schema(implementation = EleveResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Élève introuvable")
    })
    @PutMapping("/{idEleve}")
    public ResponseEntity<EleveResponseDTO> update(@PathVariable UUID idEleve, @Valid @RequestBody EleveRequestDTO request) {
        try {
            EleveResponseDTO updated = eleveService.updateEleve(idEleve, request);
            return ResponseEntity.status(HttpStatus.OK).body(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Operation(summary = "Supprimer un élève", description = "Supprimer un élève par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Élève supprimé"),
            @ApiResponse(responseCode = "404", description = "Élève introuvable")
    })
    @DeleteMapping("/{idEleve}")
    public ResponseEntity<Void> delete(@PathVariable UUID idEleve) {
        try {
            eleveService.deleteEleve(idEleve);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
