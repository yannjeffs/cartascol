package org.example.etablissementservice.eceptions;

public class FileImportException extends RuntimeException {
    public FileImportException(String message) {
        super(message);
    }
}
