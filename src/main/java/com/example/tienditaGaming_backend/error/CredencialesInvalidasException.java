package com.example.tienditaGaming_backend.error;

// 401: el correo o la contraseña no coinciden, o el token no es valido.
public class CredencialesInvalidasException extends RuntimeException {
    public CredencialesInvalidasException(String message) {
        super(message);
    }
}
