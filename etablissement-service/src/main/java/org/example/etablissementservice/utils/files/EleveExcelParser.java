package org.example.etablissementservice.utils.files;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.etablissementservice.eceptions.FileImportException;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class EleveExcelParser implements EleveFileParser{
    @Override
    public boolean supported(String fileName) {
        return fileName.toLowerCase().endsWith(".xlsx");
    }

    @Override
    public List<LineImport> read(InputStream content) throws IOException {
        DataFormatter formatter = new DataFormatter();
        List<LineImport> lines = new ArrayList<>();

        try (Workbook classer = new XSSFWorkbook(content)) {
            Sheet sheet = classer.getSheetAt(0);
            Row entete = sheet.getRow(0);
            if (entete == null || entete.getLastCellNum() <= 0 )
                throw new FileImportException("Le fichier est vide");

            int nbColumns = entete.getLastCellNum();
            List<String> columns = new ArrayList<>();
            for (int column = 0; column < nbColumns; column++)
                columns.add(HeadUtils.normalizer(formatter.formatCellValue(entete.getCell(column))));

            for (int r = 0; r <= sheet.getLastRowNum(); r++ ) {
                Row row = sheet.getRow(r);
                if (row == null)
                    continue;

                Map<String, String> values = new HashMap<>();
                for (int c = 0; c < nbColumns; c++)
                    values.put(columns.get(c), cellValue(row.getCell(c), formatter));

                if (values.values().stream().allMatch(String::isBlank))
                    continue;

                lines.add(new LineImport(r + 1, values)); // numéro de ligne Excel (1 = en-tête)
            }
        }
        return lines;
    }

    private String cellValue(Cell cell, DataFormatter formatter) {
        if (cell == null)
             return "";
        if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell))
            return cell.getLocalDateTimeCellValue().toLocalDate().toString();

        return formatter.formatCellValue(cell).trim();
    }
}
