package org.example.etablissementservice.services.interfaces;

import org.example.etablissementservice.dto.ImportReportDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public interface IEleveImportService {
    ImportReportDTO importFile(MultipartFile file, UUID idClasse);
}
