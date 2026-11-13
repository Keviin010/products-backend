package com.kevin.products_backend;

import com.kevin.products_backend.controller.ProductController;
import com.kevin.products_backend.entity.Product;
import com.kevin.products_backend.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ProductControllerTests {

    private final ProductService service = mock(ProductService.class);
    private final MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new ProductController(service)).build();

    @Test
    void crearConDatosValidosResponde200() throws Exception {
        when(service.save(any())).thenReturn(new Product());

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Teclado\",\"description\":\"Mecánico\",\"price\":150000}"))
                .andExpect(status().isOk());

        verify(service).save(any());
    }

    @Test
    void crearSinNombreResponde400() throws Exception {
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"description\":\"Mecánico\",\"price\":150000}"))
                .andExpect(status().isBadRequest());

        verify(service, never()).save(any());
    }

    @Test
    void crearConPrecioNegativoResponde400() throws Exception {
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Teclado\",\"description\":\"Mecánico\",\"price\":-5}"))
                .andExpect(status().isBadRequest());

        verify(service, never()).save(any());
    }
}
