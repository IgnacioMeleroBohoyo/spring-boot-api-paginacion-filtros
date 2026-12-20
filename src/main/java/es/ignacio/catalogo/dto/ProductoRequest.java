package es.ignacio.catalogo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ProductoRequest(
        @NotBlank String nombre,
        @NotBlank String categoria,
        @NotNull @PositiveOrZero BigDecimal precio,
        @Min(0) int stock) {
}
