package app.helper.impl;

import app.exception.CategoriaNotFoundException;
import app.helper.CategoriaHelper;
import app.model.Categoria;
import app.repository.CategoriaRepository;

import java.util.List;

public class CategoriaHelperImpl implements CategoriaHelper {
    private final CategoriaRepository categoriaRepository;

    public CategoriaHelperImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public Categoria findById(Long id) {
        return categoriaRepository.findById(id).orElseThrow(()-> new CategoriaNotFoundException(id));
    }

    @Override
    public boolean existsById(Long id) {
        return categoriaRepository.existsById(id);
    }

    @Override
    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    @Override
    public List<Categoria> findAll() {
        return categoriaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        if(!categoriaRepository.existsById(id)){
            throw new CategoriaNotFoundException(id);
        }
        categoriaRepository.deleteById(id);
    }
}
