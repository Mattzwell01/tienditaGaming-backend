package com.example.tienditaGaming_backend.dto;

import com.example.tienditaGaming_backend.model.Rol;

// Datos de la sesion abierta: los devuelve GET /api/auth/yo.
public record SesionResponse(
        Long idUsuario,
        String nombre,
        String correo,
        Rol rol
) {
}
