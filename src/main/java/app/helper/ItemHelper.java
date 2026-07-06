package app.helper;

import app.model.Item;

public interface ItemHelper {
    Item findById(Long id);
    boolean existsById(Long id);
    void existsOrThrows(Long id);
}
