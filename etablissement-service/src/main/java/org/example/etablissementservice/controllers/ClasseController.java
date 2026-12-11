package org.example.etablissementservice.controllers;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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

    @PostMapping
    public ResponseEntity<ClasseResponseDTO> create(@Valid @RequestBody ClasseRequestDTO request) {
        ClasseResponseDTO created = classeService.createClasse(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{idClasse}").buildAndExpand(created.idClasse()).toUri();

        return ResponseEntity.created(location).body(created);
    }

    @GetMapping
    public ResponseEntity<List<ClasseResponseDTO>> list(@RequestParam(required = false) UUID idEcole) {
        List<ClasseResponseDTO> classes = classeService.listAllClasses(idEcole);
        return ResponseEntity.ok(classes);
    }

    @GetMapping("/{idClasse}")
    public ResponseEntity<ClasseResponseDTO> find(@PathVariable UUID idClasse) {
        ClasseResponseDTO classe = classeService.findClasseById(idClasse);
        return ResponseEntity.ok(classe);
    }

    @PutMapping("/{idClasse}")
    public ResponseEntity<ClasseResponseDTO> update(@PathVariable UUID idClasse, @Valid @RequestBody ClasseRequestDTO request) {
        ClasseResponseDTO updated = classeService.updateClasse(idClasse, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{idClasse}")
    public ResponseEntity<Void> delete(@PathVariable UUID idClasse) {
        classeService.deleteClasse(idClasse);
        return ResponseEntity.noContent().build();
    }
}
