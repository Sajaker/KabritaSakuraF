package org.example.exception;

public class AccesoNoAutorizadoException extends Exception {
    public AccesoNoAutorizadoException(String message) {
        super(message);
    }
}