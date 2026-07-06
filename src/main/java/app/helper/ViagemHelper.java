package app.helper;

import app.model.Viagem;

public interface ViagemHelper {
    Viagem findById(Long id);
    boolean existsById(Long id);

}
