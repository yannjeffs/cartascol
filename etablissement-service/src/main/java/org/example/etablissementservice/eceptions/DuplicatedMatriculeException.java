package org.example.etablissementservice.eceptions;

public class DuplicatedMatriculeException extends RuntimeException {
    public DuplicatedMatriculeException(String matricule) {
        super("Le matricule " + matricule + " est déjà utilisé pour un autre élève.");
    }
}
