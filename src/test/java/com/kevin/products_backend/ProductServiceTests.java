package com.kevin.products_backend;

import com.kevin.products_backend.entity.Product;
import com.kevin.products_backend.repository.ProductRepository;
import com.kevin.products_backend.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProductServiceTests {

    private final ProductRepository repository = mock(ProductRepository.class);
    private final ProductService service = new ProductService(repository);

    private Product product(Long id) {
        Product product = new Product();
        product.setId(id);
        product.setName("Teclado");
        product.setDescription("Teclado mecánico");
        product.setPrice(150000.0);
        return product;
    }

    @Test
    void findAllDevuelveLosProductosDelRepositorio() {
        when(repository.findAll()).thenReturn(List.of(product(1L), product(2L)));

        assertEquals(2, service.findAll().size());
    }

    @Test
    void saveIgnoraElIdQueLlegaYCreaUnProductoNuevo() {
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Product result = service.save(product(99L));

        assertNull(result.getId());
    }

    @Test
    void updateConservaElIdDeLaRuta() {
        when(repository.existsById(3L)).thenReturn(true);
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Product result = service.update(3L, product(null));

        assertEquals(3L, result.getId());
    }

    @Test
    void updateDeUnProductoQueNoExisteDaError() {
        when(repository.existsById(7L)).thenReturn(false);

        assertThrows(ResponseStatusException.class, () -> service.update(7L, product(null)));
        verify(repository, never()).save(any());
    }

    @Test
    void deleteDeUnProductoQueNoExisteDaError() {
        when(repository.existsById(7L)).thenReturn(false);

        assertThrows(ResponseStatusException.class, () -> service.delete(7L));
        verify(repository, never()).deleteById(any());
    }

    @Test
    void deleteBorraElProductoQueExiste() {
        when(repository.existsById(4L)).thenReturn(true);

        service.delete(4L);

        verify(repository).deleteById(4L);
    }
}
