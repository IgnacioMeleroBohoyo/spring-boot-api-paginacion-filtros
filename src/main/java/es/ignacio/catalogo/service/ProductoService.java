package es.ignacio.catalogo.service;

import es.ignacio.catalogo.dto.ProductoRequest;
import es.ignacio.catalogo.dto.ProductoResponse;
import es.ignacio.catalogo.exception.RecursoNoEncontradoException;
import es.ignacio.catalogo.model.Producto;
import es.ignacio.catalogo.repository.ProductoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public Page<ProductoResponse> buscar(String nombre, String categoria,
                                         BigDecimal precioMax, Pageable pageable) {
        // Los textos en blanco cuentan como "sin filtro".
        String nombreFiltro = (nombre == null || nombre.isBlank()) ? null : nombre.trim();
        String categoriaFiltro = (categoria == null || categoria.isBlank()) ? null : categoria.trim();
        return repository.buscar(nombreFiltro, categoriaFiltro, precioMax, pageable)
                .map(ProductoResponse::desde);
    }

    @Transactional(readOnly = true)
    public ProductoResponse obtener(Long id) {
        return repository.findById(id)
                .map(ProductoResponse::desde)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado: " + id));
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest request) {
        Producto guardado = repository.save(new Producto(
                request.nombre(), request.categoria(), request.precio(), request.stock()));
        return ProductoResponse.desde(guardado);
    }
}
