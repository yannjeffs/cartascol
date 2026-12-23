package org.example.etablissementservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.etablissementservice.dto.ImportReportDTO;
import org.example.etablissementservice.services.interfaces.IEleveImportService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/eleves/import")
@Tag(name = "Import élèves", description = "Endpoints for importing students")
public class ImportEleveController {
    private final IEleveImportService importService;

    @Operation(summary = "Importer des élèves", description = "Importer une liste d'élèves depuis un fichier CSV ou Excel dans une classe")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Fichier importé, avec le rapport des lignes traitées",
                    content = @Content(schema = @Schema(implementation = ImportReportDTO.class))),
            @ApiResponse(responseCode = "400", description = "Fichier ou identifiant de classe invalide")
    })
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ImportReportDTO> importer(
            @Parameter(description = "Fichier CSV ou Excel contenant les élèves", required = true)
            @RequestParam("file") MultipartFile file,
            @Parameter(description = "Identifiant de la classe de destination", required = true)
            @RequestParam("idClasse") UUID idClasse) {
        return ResponseEntity.ok(importService.importFile(file, idClasse));
    }
}
