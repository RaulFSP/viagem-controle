package app.dto.request;

import app.model.enums.NaturezaPessoa;

public record PessoaRequest(String nome, NaturezaPessoa naturezaPessoa) {
}
