package app.dto.request;

public record ItemRequest(
        String nome,
        String descricao,
        Long categoriaId,
        Long viagemId) {
}
