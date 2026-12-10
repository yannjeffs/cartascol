package org.example.etablissementservice.eceptions;

public class ClasseNotFoundException extends RuntimeException {
    public ClasseNotFoundException(String message) {
        super(message);
    }
}
