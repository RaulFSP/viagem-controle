package app.service.impl;

import app.dto.request.CategoriaRequest;
import app.dto.response.CategoriaResponse;
import app.dto.response.CategoriaSummaryResponse;
import app.helper.CategoriaHelper;
import app.mapper.CategoriaMapper;
import app.model.Categoria;
import app.service.CategoriaService;
import jakarta.transaction.Transactional;

import java.util.List;

public class CategoriaServiceImpl implements CategoriaService {
    private final CategoriaHelper categoriaHelper;
    private final CategoriaMapper categoriaMapper;

    public CategoriaServiceImpl(CategoriaHelper categoriaHelper, CategoriaMapper categoriaMapper) {
        this.categoriaHelper = categoriaHelper;
        this.categoriaMapper = categoriaMapper;
    }

    @Transactional
    @Override
    public CategoriaSummaryResponse createCategoria(CategoriaRequest request) {
        Categoria categoria = categoriaMapper.toModel(request);
        categoriaHelper.save(categoria);
        return categoriaMapper.toSummaryResponse(categoria);
    }

    @Transactional
    @Override
    public CategoriaSummaryResponse updateCategoria(Long id,CategoriaRequest request) {
        Categoria categoria = categoriaHelper.findById(id);
        categoriaMapper.update(request,categoria);
        categoriaHelper.save(categoria);
        return categoriaMapper.toSummaryResponse(categoria);
    }

    @Override
    public CategoriaResponse findById(Long id) {
        Categoria categoria =categoriaHelper.findById(id);
        return categoriaMapper.toResponse(categoria);
    }

    @Override
    public List<CategoriaSummaryResponse> findAll() {
        return categoriaHelper.findAll().stream().map(c->categoriaMapper.toSummaryResponse(c)).toList();

    }

    @Override
    public void deleteById(Long id) {
        categoriaHelper.existsById(id);
    }
}
