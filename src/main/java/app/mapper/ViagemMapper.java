package app.mapper;

import app.dto.request.ViagemRequest;
import app.dto.response.ViagemResponse;
import app.model.Viagem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ViagemMapper {
    @Mapping(target = "id",ignore = true)
    Viagem toModel(ViagemRequest request);
    ViagemResponse toResponse(Viagem viagem);
}
