package org.example.etablissementservice.eceptions;

import java.util.UUID;

public class ClasseNotFoundException extends RuntimeException {
    public ClasseNotFoundException(UUID idClasse) {
        super("Aucune classe avec l'identifiant "+ idClasse);
    }
}
