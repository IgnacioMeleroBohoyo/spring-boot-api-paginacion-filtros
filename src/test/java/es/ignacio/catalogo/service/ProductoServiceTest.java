package es.ignacio.catalogo.service;

import es.ignacio.catalogo.dto.ProductoResponse;
import es.ignacio.catalogo.exception.RecursoNoEncontradoException;
import es.ignacio.catalogo.model.Producto;
import es.ignacio.catalogo.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository repository;

    @InjectMocks
    private ProductoService service;

    @Test
    void buscarConvierteTextoEnBlancoEnSinFiltro() {
        Pageable pageable = PageRequest.of(0, 2);
        Producto teclado = new Producto("Teclado", "perifericos", new BigDecimal("49.90"), 12);
        when(repository.buscar(null, "perifericos", null, pageable))
                .thenReturn(new PageImpl<>(List.of(teclado), pageable, 1));

        Page<ProductoResponse> resultado = service.buscar("  ", "perifericos", null, pageable);

        assertEquals(1, resultado.getTotalElements());
        assertEquals("Teclado", resultado.getContent().get(0).nombre());
        verify(repository).buscar(null, "perifericos", null, pageable);
    }

    @Test
    void obtenerLanzaExcepcionSiNoExiste() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> service.obtener(99L));
    }
}
