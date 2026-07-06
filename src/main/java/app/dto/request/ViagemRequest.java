package app.dto.request;

import app.model.enums.NaturezaViagem;

import java.time.LocalDate;

public record ViagemRequest(LocalDate dataOcorrencia, Long destinoId, Long operadorId, NaturezaViagem naturezaViagem) {
}
