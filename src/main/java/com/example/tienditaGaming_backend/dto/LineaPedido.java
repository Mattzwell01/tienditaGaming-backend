package com.example.tienditaGaming_backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record LineaPedido(
        @NotNull(message = "Falta el producto") Long productoId,
        @NotNull(message = "Falta la cantidad")@Min(value = 1, message = "La cantidad minima es 1") Integer cantidad
) {
}
