package app.exception;

public class PessoaNotFoundException extends RuntimeException {
    public PessoaNotFoundException(Long id) {
        super("Pessoa de ID %d não encontrada".formatted(id));
    }
}
