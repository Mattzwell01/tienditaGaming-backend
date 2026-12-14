package com.example.tienditaGaming_backend.dto;

import com.example.tienditaGaming_backend.model.Rol;

// Lo que devuelve el login: el token y los datos publicos del usuario.
// Nunca se devuelve el hash de la contraseña.
public record AuthResponse(
        String token,
        Long idUsuario,
        String nombre,
        String correo,
        Rol rol
) {
}
