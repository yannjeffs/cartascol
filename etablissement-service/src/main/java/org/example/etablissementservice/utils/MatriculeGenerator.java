package org.example.etablissementservice.utils;

import org.example.etablissementservice.entities.Classe;
import org.example.etablissementservice.entities.Ecole;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.text.Normalizer;
import java.time.Year;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
/**
 * Matricule de 15 caractères : ECOLE(3) + ANNEE(2) + CLASSE(3) + ALEATOIRE(7 chiffres).
 */
public class MatriculeGenerator {
    private static final int TENTATIVES_MAX = 10;
    private static final int NB_CHIFFRES = 7;
    private static final Pattern ANNEE = Pattern.compile("(\\d{4})");

    private final SecureRandom random = new SecureRandom();

    public String generate(Ecole ecole, Classe classe, Predicate<String> alreadyUsed) {
        String prefix = prefixe(ecole, classe);
        for (int i = 0; i < TENTATIVES_MAX; i++) {
            String matricule = prefix + randomNumber();
            if (!alreadyUsed.test(matricule))
                return matricule;
        }
        throw new IllegalStateException("Impossible de générer un matricule unique pour le préfixe " + prefix);
    }

    private String prefixe(Ecole ecole, Classe classe) {
        // Adaptez ces trois getters aux noms de vos champs (ex : getSchoolYear())
        String codeEcole = alphanumerique(ecole.getCodeSchool(), 3);
        String year = beginYear(classe.getSchoolYear());
        String codeClasse = classeCode(classe.getName());
        return codeEcole + year + codeClasse;
    }

    private String beginYear(String schoolYear) {
        int year = Year.now().getValue();
        if (schoolYear != null) {
            Matcher matcher = ANNEE.matcher(schoolYear);
            if (matcher.find())
                year = Integer.parseInt(matcher.group(1));
        }
        return String.format("%02d", year % 100);
    }

    /** 2 premiers caractères + dernier caractère du nom (ex : "6ème A" -> "6EA"). */
    private String classeCode(String name) {
        String s = clean(name);
        if (s.length() <= 3)
            return complete(s, 3);
        return s.substring(0, 2) + s.charAt(s.length() - 1);
    }

    private String alphanumerique(String value, int length) {
        return complete(clean(value), length).substring(0, length);
    }

    private String clean(String value) {
        if (value == null)
            return "";
        String whithoutAccents = Normalizer.normalize(value, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return whithoutAccents.replaceAll("[^a-zA-Z0-9]", "").toUpperCase();
    }

    private String complete(String value, int length) {
        StringBuilder sb = new StringBuilder(value);
        while (sb.length() < length)
            sb.append('X');
        return sb.toString();
    }

    private String randomNumber() {
        StringBuilder sb = new StringBuilder(NB_CHIFFRES);
        for (int i = 0;  i < NB_CHIFFRES; i++)
            sb.append(random.nextInt(10));
        return sb.toString();
    }
}
