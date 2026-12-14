package com.example.tienditaGaming_backend.error;

// 409: el correo ya esta registrado en otra cuenta.
public class CorreoDuplicadoException extends RuntimeException {
    public CorreoDuplicadoException(String message) {
        super(message);
    }
}
