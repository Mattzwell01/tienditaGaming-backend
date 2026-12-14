package com.example.tienditaGaming_backend.dto;

import com.example.tienditaGaming_backend.model.Rol;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Alta y edicion de usuarios desde el panel de administracion.
// La contraseña es opcional: si viene vacia se conserva la que ya existe.
public record UsuarioRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre admite hasta 100 caracteres")
        String nombre,

        @NotBlank(message = "El correo es obligatorio")
        @Size(max = 100, message = "El correo admite hasta 100 caracteres")
        @Email(message = "El correo no tiene un formato valido")
        @Pattern(regexp = "^[^@\\s]+@(duoc\\.cl|profesor\\.duoc\\.cl|gmail\\.com)$",
                message = "Solo se permiten correos @duoc.cl, @profesor.duoc.cl o @gmail.com")
        String correo,

        @Size(max = 20, message = "El telefono admite hasta 20 caracteres")
        String telefono,

        @NotBlank(message = "La region es obligatoria")
        String region,

        @NotBlank(message = "La comuna es obligatoria")
        String comuna,

        Rol rol,

        @Size(min = 4, max = 10, message = "La contraseña debe tener entre 4 y 10 caracteres")
        String password
) {
}
