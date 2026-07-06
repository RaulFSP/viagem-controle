package app.dto.response;

import app.model.enums.NaturezaPessoa;

public record PessoaResponse(Long id, String nome, NaturezaPessoa naturezaPessoa) {
}
