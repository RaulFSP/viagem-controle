package app.helper;

import app.model.Pessoa;

public interface PessoaHelper {
    Pessoa findById(Long id);
    boolean existsById(Long id);
}
