package app.helper;

import app.model.Categoria;

import java.util.List;

public interface CategoriaHelper {
    Categoria findById(Long id);
    boolean existsById(Long id);
    List<Categoria> findAll();
    Categoria save(Categoria categoria);
    void deleteById(Long id);
}
