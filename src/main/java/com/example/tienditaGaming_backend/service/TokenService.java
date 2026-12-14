package com.example.tienditaGaming_backend.service;

import com.example.tienditaGaming_backend.model.Rol;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

// Sesiones en memoria: cada token es una sesion abierta con una fecha de vencimiento.
// TODO: reemplazar por JWT + Spring Security cuando la pauta pida autenticacion real.
@Service
public class TokenService {

    private static final long DURACION_MILLIS = 8L * 60 * 60 * 1000; // 8 horas

    private final Map<String, Sesion> sesiones = new ConcurrentHashMap<>();

    public String emitir(Long idUsuario, String nombre, String correo, Rol rol) {
        String token = UUID.randomUUID() + "-" + UUID.randomUUID();
        Sesion sesion = new Sesion(idUsuario, nombre, correo, rol, Instant.now().plusMillis(DURACION_MILLIS));
        sesiones.put(token, sesion);
        return token;
    }

    // Acepta el token solo o el encabezado completo "Bearer <token>".
    public Optional<Sesion> leer(String authorization) {
        if (authorization == null || authorization.isBlank()) {
            return Optional.empty();
        }
        String token = authorization.startsWith("Bearer ") ? authorization.substring(7).trim() : authorization.trim();
        Sesion sesion = sesiones.get(token);
        if (sesion == null) {
            return Optional.empty();
        }
        if (sesion.expira().isBefore(Instant.now())) {
            sesiones.remove(token);
            return Optional.empty();
        }
        return Optional.of(sesion);
    }

    public void revocar(String authorization) {
        if (authorization == null || authorization.isBlank()) {
            return;
        }
        String token = authorization.startsWith("Bearer ") ? authorization.substring(7).trim() : authorization.trim();
        sesiones.remove(token);
    }

    public record Sesion(Long idUsuario, String nombre, String correo, Rol rol, Instant expira) {
    }
}
