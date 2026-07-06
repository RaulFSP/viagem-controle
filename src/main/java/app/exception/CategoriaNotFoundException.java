package app.exception;

public class CategoriaNotFoundException extends RuntimeException {
    public CategoriaNotFoundException(Long id) {
        super("Categoria de id %d não encontrada".formatted(id));
    }
}
