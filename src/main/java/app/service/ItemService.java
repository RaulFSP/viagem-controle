package app.service;

import app.dto.request.ItemRequest;
import app.dto.request.ItemUpdateRequest;
import app.dto.response.ItemResponse;

import java.util.List;

public interface ItemService {
    ItemResponse createItem(ItemRequest request);
    ItemResponse updateItem(Long id, ItemUpdateRequest request);
    void deletebyId(Long id);
    ItemResponse findById(Long id);
    List<ItemResponse> findAll();
}
