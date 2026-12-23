package org.example.etablissementservice.utils.files;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.example.etablissementservice.eceptions.FileImportException;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class EleveCsvParser implements EleveFileParser {
    @Override
    public boolean supported(String fileName) {
        return fileName.toLowerCase().endsWith(".csv");
    }

    @Override
    public List<LineImport> read(InputStream content) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(content, StandardCharsets.UTF_8));

        // Ignore le BOM UTF-8 éventuel (fichiers exportés par Excel)
        reader.mark(1);
        if (reader.read() != 0xFEFF)
            reader.reset();

        // Détection du séparateur sur la ligne d'en-tête
        reader.mark(819200);
        String firstLine = reader.readLine();
        reader.reset();
        if (firstLine == null || firstLine.isBlank())
            throw new FileImportException("Le fichier est vide");

        char separator = firstLine.contains(";") ? ';' : ',';

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setDelimiter(separator)
                .setHeader()
                .setSkipHeaderRecord(true)
                .setTrim(true)
                .build();

        List<LineImport> lines = new ArrayList<>();
        try (CSVParser parser = format.parse(reader)) {
            int number = 1; // la ligne 1 est l'en-tête
            for (CSVRecord record : parser) {
                number++;
                Map<String, String> values = new HashMap<>();
                record.toMap().forEach((column, value) ->
                        values.put(HeadUtils.normalizer(column), value == null ? "" : value.trim()));
                if (values.values().stream().allMatch(String::isBlank))
                    continue; // ligne vide
                lines.add(new LineImport(number, values));
            }
        }

        return lines;
    }
}
