package app.exception;

public class ViagemNotFoundException extends RuntimeException {
    public ViagemNotFoundException(Long id) {
        super("Viagem de ID %d não encontrado".formatted(id));
    }
}
