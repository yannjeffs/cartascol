package org.example.etablissementservice.events;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ImportedElevesEvent(
        UUID idImport,
        UUID idEcole,
        UUID idClasse,
        int totalLines,
        int importedLines,
        int linesWithError,
        Instant dateImport,
        List<UUID> idEleves
) {
}
