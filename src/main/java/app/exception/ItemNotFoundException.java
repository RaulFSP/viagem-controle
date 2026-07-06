package app.exception;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(Long id) {
        super("Item de id %d não encontrado".formatted(id));
    }
}
