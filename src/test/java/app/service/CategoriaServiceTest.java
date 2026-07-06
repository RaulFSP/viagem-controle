package app.service;

import app.dto.request.CategoriaRequest;
import app.dto.response.CategoriaResponse;
import app.dto.response.CategoriaSummaryResponse;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.jdbc.DataJdbcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
class CategoriaServiceTest {

    @Autowired
    CategoriaService categoriaService;

    @Test
    void createCategoria() {
        CategoriaRequest request = new CategoriaRequest("uniformes");
        CategoriaSummaryResponse response = categoriaService.createCategoria(request);
        assertNotNull(response);
        assertEquals(request.nome(),response.nome());
    }

    @Test
    void updateCategoria() {
        CategoriaRequest request = new CategoriaRequest("uniformes");
        CategoriaSummaryResponse response = categoriaService.createCategoria(request);
        assertNotNull(response);
        assertEquals(request.nome(),response.nome());
        CategoriaRequest updateRequest = new CategoriaRequest("camisetas");
        CategoriaSummaryResponse updateResponse = categoriaService.updateCategoria(response.id(),updateRequest);
        assertEquals(updateRequest.nome(),updateResponse.nome());
    }

    @Test
    void findById() {
        CategoriaRequest request = new CategoriaRequest("uniformes");
        CategoriaSummaryResponse response = categoriaService.createCategoria(request);
        assertNotNull(response);
        assertEquals(request.nome(),response.nome());
         CategoriaResponse found =categoriaService.findById(response.id());
         assertNotNull(found);
         assertEquals(response.id(),found.id());
         assertEquals(response.nome(),found.nome());
    }

    @Test
    void findAll() {
        CategoriaRequest request = new CategoriaRequest("uniformes");
        CategoriaSummaryResponse response = categoriaService.createCategoria(request);
        assertNotNull(response);
        assertEquals(request.nome(),response.nome());
        var categorias = categoriaService.findAll();
        assertEquals(1l,categorias.size());
    }

    @Test
    void deleteById() {
        CategoriaRequest request = new CategoriaRequest("uniformes");
        CategoriaSummaryResponse response = categoriaService.createCategoria(request);
        assertNotNull(response);
        assertEquals(request.nome(),response.nome());
        categoriaService.deleteById(response.id());
    }
}