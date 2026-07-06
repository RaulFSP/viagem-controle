package app.service;

import app.dto.request.PessoaRequest;
import app.dto.response.PessoaResponse;

public interface PessoaService {
    PessoaResponse createPessoa(PessoaRequest request);

}
