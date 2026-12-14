package com.example.tienditaGaming_backend.dto;

import com.example.tienditaGaming_backend.model.Rol;

import java.time.LocalDateTime;

// Vista publica de un usuario: sin hash ni sal, para el panel de administracion.
public record UsuarioResponse(
        Long id,
        String nombre,
        String correo,
        String telefono,
        String region,
        String comuna,
        Rol rol,
        LocalDateTime fechaRegistro
) {
}
