package app.helper.impl;

import app.exception.PessoaNotFoundException;
import app.helper.PessoaHelper;
import app.model.Pessoa;
import app.repository.PessoaRepository;

public class PessoaHelperImpl implements PessoaHelper {
    private final PessoaRepository pessoaRepository;

    public PessoaHelperImpl(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }

    @Override
    public Pessoa findById(Long id) {
        return pessoaRepository.findById(id).orElseThrow(()-> new PessoaNotFoundException(id));
    }

    @Override
    public boolean existsById(Long id) {
        return pessoaRepository.existsById(id);
    }
}
