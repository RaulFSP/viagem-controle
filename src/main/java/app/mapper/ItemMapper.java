package app.mapper;

import app.dto.request.ItemRequest;
import app.dto.request.ItemUpdateRequest;
import app.dto.response.ItemResponse;
import app.model.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = CategoriaMapper.class)
public interface ItemMapper {
    @Mapping(target = "id", ignore = true)
    Item toModel(ItemRequest request);

    ItemResponse toResponse(Item item);
    void updateItem(ItemUpdateRequest request, @MappingTarget Item item);
}
