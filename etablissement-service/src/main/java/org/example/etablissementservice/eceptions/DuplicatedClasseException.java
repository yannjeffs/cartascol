package org.example.etablissementservice.eceptions;

public class DuplicatedClasseException extends RuntimeException {
    public DuplicatedClasseException(String message) {
        super(message);
    }
}
