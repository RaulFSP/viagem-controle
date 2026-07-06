package app.service.impl;

import app.dto.request.ViagemRequest;
import app.dto.response.ViagemResponse;
import app.helper.PessoaHelper;
import app.helper.ViagemHelper;
import app.mapper.ViagemMapper;
import app.model.Pessoa;
import app.model.Viagem;
import app.repository.ViagemRepository;
import app.service.ViagemService;
import jakarta.transaction.Transactional;

public class ViagemServiceImpl implements ViagemService {
    private final ViagemRepository viagemRepository;
    private final ViagemHelper viagemHelper;
    private final PessoaHelper pessoaHelper;
    private final ViagemMapper viagemMapper;

    public ViagemServiceImpl(ViagemRepository viagemRepository,
                             ViagemHelper viagemHelper,
                             PessoaHelper pessoaHelper,
                             ViagemMapper viagemMapper) {
        this.viagemRepository = viagemRepository;
        this.viagemHelper = viagemHelper;
        this.pessoaHelper = pessoaHelper;
        this.viagemMapper = viagemMapper;
    }

    @Transactional
    @Override
    public ViagemResponse createViagem(ViagemRequest request) {
        Viagem viagem = viagemMapper.toModel(request);
        Pessoa destino = pessoaHelper.findById(request.destinoId());
        Pessoa operador = pessoaHelper.findById(request.operadorId());
        viagemRepository.saveAndFlush(viagem);
        return viagemMapper.toResponse(viagem);
    }

    @Override
    public ViagemResponse findById(Long id) {
        Viagem viagem = viagemHelper.findById(id);
        return viagemMapper.toResponse(viagem);
    }
}
