package org.example.etablissementservice.controllers;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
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

    @GetMapping
    public ResponseEntity<List<EcoleResponseDTO>> findAllSchools() {
        return ResponseEntity.ok().body(ecoleService.listAllSchools());
    }

    @GetMapping("/{idEcole}")
    public ResponseEntity<EcoleResponseDTO> findSchoolById(@PathVariable UUID idEcole) {
        try {
            return ResponseEntity.ok().body(ecoleService.findSchoolById(idEcole));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{idEcole}")
    public ResponseEntity<EcoleResponseDTO> update(@PathVariable UUID idEcole, @Valid @RequestBody EcoleRequestDTO request) {
        try {
            EcoleResponseDTO updated = ecoleService.updateSchool(idEcole, request);
            return ResponseEntity.ok().body(updated);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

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
