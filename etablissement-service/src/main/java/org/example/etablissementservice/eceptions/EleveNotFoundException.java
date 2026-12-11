package org.example.etablissementservice.eceptions;

import java.util.UUID;

public class EleveNotFoundException extends RuntimeException {
    public EleveNotFoundException(UUID idEleve) {
        super("Aucun élève avec l'identifiant " + idEleve);
    }
}
