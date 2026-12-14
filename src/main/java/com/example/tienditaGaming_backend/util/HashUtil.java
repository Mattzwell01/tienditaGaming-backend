package com.example.tienditaGaming_backend.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HexFormat;

// Hash de contraseñas con SHA-256 y sal por usuario.
// Es simple y no agrega dependencias; para producción se debe reemplazar por BCrypt.
public final class HashUtil {

    private static final SecureRandom ALEATORIO = new SecureRandom();

    private HashUtil() {
    }

    public static String nuevoSalt() {
        byte[] bytes = new byte[16];
        ALEATORIO.nextBytes(bytes);
        return HexFormat.of().formatHex(bytes);
    }

    public static String hash(String password, String salt) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] resultado = digest.digest((salt + password).getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(resultado);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No se pudo calcular el hash de la contraseña", e);
        }
    }

    public static boolean coincide(String password, String salt, String hashGuardado) {
        return hash(password, salt).equals(hashGuardado);
    }
}
