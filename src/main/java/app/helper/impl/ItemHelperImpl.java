package app.helper.impl;

import app.exception.ItemNotFoundException;
import app.helper.ItemHelper;
import app.model.Item;
import app.repository.ItemRepository;

public class ItemHelperImpl implements ItemHelper {
    private final ItemRepository itemRepository;

    public ItemHelperImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public Item findById(Long id) {
        return itemRepository.findById(id).orElseThrow(()-> new ItemNotFoundException(id));
    }

    @Override
    public boolean existsById(Long id) {
        return itemRepository.existsById(id);
    }

    @Override
    public void existsOrThrows(Long id) {
        if(!itemRepository.existsById(id)){
            throw new ItemNotFoundException(id);
        }
    }
}
