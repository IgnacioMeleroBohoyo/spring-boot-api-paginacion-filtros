package es.ignacio.catalogo.dto;

import es.ignacio.catalogo.model.Producto;

import java.math.BigDecimal;

public record ProductoResponse(Long id, String nombre, String categoria,
                               BigDecimal precio, int stock) {

    public static ProductoResponse desde(Producto producto) {
        return new ProductoResponse(producto.getId(), producto.getNombre(),
                producto.getCategoria(), producto.getPrecio(), producto.getStock());
    }
}
