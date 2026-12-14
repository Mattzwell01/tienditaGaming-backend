package com.example.tienditaGaming_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Reglas de validacion del registro (las mismas que se aplican en el formulario):
// correo solo en los dominios permitidos y contraseña de 4 a 10 caracteres.
public record RegistroRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre admite hasta 100 caracteres")
        String nombre,

        @NotBlank(message = "El correo es obligatorio")
        @Size(max = 100, message = "El correo admite hasta 100 caracteres")
        @Email(message = "El correo no tiene un formato valido")
        @Pattern(regexp = "^[^@\\s]+@(duoc\\.cl|profesor\\.duoc\\.cl|gmail\\.com)$",
                message = "Solo se permiten correos @duoc.cl, @profesor.duoc.cl o @gmail.com")
        String correo,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 4, max = 10, message = "La contraseña debe tener entre 4 y 10 caracteres")
        String password,

        @Size(max = 20, message = "El telefono admite hasta 20 caracteres")
        String telefono,

        @NotBlank(message = "La region es obligatoria")
        String region,

        @NotBlank(message = "La comuna es obligatoria")
        String comuna
) {
}
