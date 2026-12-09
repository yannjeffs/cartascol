package org.example.etablissementservice.eceptions;

public class DuplicatedSchoolCodeException extends RuntimeException {
    public DuplicatedSchoolCodeException(String message) {
        super(message);
    }
}
