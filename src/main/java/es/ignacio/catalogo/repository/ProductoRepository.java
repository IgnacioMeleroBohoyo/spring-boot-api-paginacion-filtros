package es.ignacio.catalogo.repository;

import es.ignacio.catalogo.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /**
     * Filtros opcionales: cada condición se ignora si su parámetro es nulo,
     * así un único método cubre todas las combinaciones de búsqueda.
     */
    @Query("""
            SELECT p FROM Producto p
            WHERE (:nombre IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')))
              AND (:categoria IS NULL OR p.categoria = :categoria)
              AND (:precioMax IS NULL OR p.precio <= :precioMax)
            """)
    Page<Producto> buscar(@Param("nombre") String nombre,
                          @Param("categoria") String categoria,
                          @Param("precioMax") BigDecimal precioMax,
                          Pageable pageable);
}
