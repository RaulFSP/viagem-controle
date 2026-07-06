package app.service;

import app.dto.request.CategoriaRequest;
import app.dto.response.CategoriaResponse;
import app.dto.response.CategoriaSummaryResponse;
import app.model.Categoria;

import java.util.List;

public interface CategoriaService {

    CategoriaSummaryResponse createCategoria(CategoriaRequest request);
    CategoriaSummaryResponse updateCategoria(Long id,CategoriaRequest request);
    CategoriaResponse findById(Long id);
    List<CategoriaSummaryResponse> findAll();
    void deleteById(Long id);


}
