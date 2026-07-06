package app.dto.response;

import app.model.enums.NaturezaViagem;

import java.time.LocalDate;
import java.util.List;

public record ViagemResponse(Long id,
                             LocalDate dataOcorrencia,
                             NaturezaViagem natureza,
                             PessoaResponse destino,
                             PessoaResponse operador,
                             boolean isConcluida,
                             List<ItemResponse> itens) {
}
