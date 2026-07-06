package app.helper.impl;

import app.exception.ViagemNotFoundException;
import app.helper.ViagemHelper;
import app.model.Viagem;
import app.repository.ViagemRepository;

public class ViagemHelperImpl implements ViagemHelper {
    private final ViagemRepository viagemRepository;

    public ViagemHelperImpl(ViagemRepository viagemRepository) {
        this.viagemRepository = viagemRepository;
    }

    @Override
    public Viagem findById(Long id) {
        return viagemRepository.findById(id).orElseThrow(()-> new ViagemNotFoundException(id));
    }

    @Override
    public boolean existsById(Long id) {
        return viagemRepository.existsById(id);
    }
}
