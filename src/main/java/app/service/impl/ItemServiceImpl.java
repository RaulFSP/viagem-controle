package app.service.impl;

import app.dto.request.ItemRequest;
import app.dto.request.ItemUpdateRequest;
import app.dto.response.ItemResponse;
import app.helper.CategoriaHelper;
import app.helper.ItemHelper;
import app.helper.ViagemHelper;
import app.mapper.ItemMapper;
import app.model.Categoria;
import app.model.Item;
import app.model.Viagem;
import app.repository.ItemRepository;
import app.service.ItemService;
import jakarta.transaction.Transactional;

import java.util.List;

public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;
    private final ItemHelper itemHelper;
    private final CategoriaHelper categoriaHelper;
    private final ViagemHelper viagemHelper;

    public ItemServiceImpl(ItemRepository itemRepository, ItemMapper itemMapper, ItemHelper itemHelper, CategoriaHelper categoriaHelper, ViagemHelper viagemHelper) {
        this.itemRepository = itemRepository;
        this.itemMapper = itemMapper;
        this.itemHelper = itemHelper;
        this.categoriaHelper = categoriaHelper;
        this.viagemHelper = viagemHelper;
    }

    @Transactional
    @Override
    public ItemResponse createItem(ItemRequest request) {
        Item item = itemMapper.toModel(request);
        Viagem viagem = viagemHelper.findById(request.viagemId());
        Categoria categoria = categoriaHelper.findById(request.categoriaId());
        item.setViagem(viagem);
        item.setCategoria(categoria);
        itemRepository.save(item);
        return itemMapper.toResponse(item);
    }

    @Transactional
    @Override
    public ItemResponse updateItem(Long id, ItemUpdateRequest request) {
        Item item =  itemHelper.findById(id);
        itemMapper.updateItem(request,item);
        itemRepository.save(item);
        return itemMapper.toResponse(item);
    }

    @Override
    public void deletebyId(Long id) {
        itemHelper.existsOrThrows(id);
        itemRepository.deleteById(id);
    }

    @Override
    public ItemResponse findById(Long id) {
        Item item = itemHelper.findById(id);
        return itemMapper.toResponse(item);

    }

    @Override
    public List<ItemResponse> findAll() {
        return itemRepository.findAll().stream().map(i->itemMapper.toResponse(i)).toList();
    }
}
