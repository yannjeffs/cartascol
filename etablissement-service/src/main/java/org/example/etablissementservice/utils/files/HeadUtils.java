package org.example.etablissementservice.utils.files;

import lombok.NoArgsConstructor;

import java.text.Normalizer;

@NoArgsConstructor
public final class HeadUtils {
    /** "Date de naissance" -> "datedenaissance" (minuscules, sans accents ni séparateurs). */
    public static String normalizer(String value) {
        if (value == null)
            return "";
        return Normalizer.normalize(value, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replaceAll("[^A-Za-z0-9]", "")
                .toLowerCase();
    }
}
