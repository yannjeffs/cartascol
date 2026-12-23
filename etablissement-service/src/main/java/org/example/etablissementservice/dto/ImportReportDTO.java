package org.example.etablissementservice.dto;

import java.util.List;

public record ImportReportDTO(
        int totalLines,
        int importedLines,
        int linesWithError,
        List<ImportErrorDTO> errors
) {
}
