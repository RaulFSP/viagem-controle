package app.dto.response;

public record ItemResponse(
        Long id,
                           String nome,
                           String descricao,
                           CategoriaSummaryResponse categoria
                           ) {
}
