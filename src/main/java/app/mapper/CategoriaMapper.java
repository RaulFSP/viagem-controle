package app.mapper;

import app.dto.request.CategoriaRequest;
import app.dto.response.CategoriaResponse;
import app.dto.response.CategoriaSummaryResponse;
import app.model.Categoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {
    @Mapping(target = "id", ignore = true)
    Categoria toModel(CategoriaRequest request);
    CategoriaResponse toResponse(Categoria categoria);
    CategoriaSummaryResponse toSummaryResponse(Categoria categoria);
    void update(CategoriaRequest request, @MappingTarget Categoria categoria);

}
