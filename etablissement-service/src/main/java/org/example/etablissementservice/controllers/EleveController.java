package org.example.etablissementservice.controllers;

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

    @GetMapping
    public ResponseEntity<List<EleveResponseDTO>> list(@RequestParam(required = false) UUID idEcole,
                                                       @RequestParam(required = false) UUID idClasse) {
        return ResponseEntity.ok(eleveService.listAll(idEcole, idClasse));
    }

    @GetMapping("/{idEleve}")
    public ResponseEntity<EleveResponseDTO> find(@PathVariable UUID idEleve) {
        try {
            EleveResponseDTO eleve = eleveService.findEleve(idEleve);
            return ResponseEntity.ok(eleve);
        } catch (Exception e) {
            return  ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{idEleve}")
    public ResponseEntity<EleveResponseDTO> update(@PathVariable UUID idEleve, @Valid @RequestBody EleveRequestDTO request) {
        try {
            EleveResponseDTO updated = eleveService.updateEleve(idEleve, request);
            return ResponseEntity.status(HttpStatus.OK).body(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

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
