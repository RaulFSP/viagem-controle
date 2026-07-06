package app.mapper;

import app.dto.request.ItemRequest;
import app.dto.request.ItemUpdateRequest;
import app.dto.response.ItemResponse;
import app.model.Item;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ItemMapperTest {
@Autowired
private ItemMapper itemMapper;
    @Test
    void toModel() {
        ItemRequest request = new ItemRequest("camisa","camisa manga long azul",1l,1l);
        Item item = itemMapper.toModel(request);
        assertNotNull(item);
        assertEquals(request.nome(),item.getNome());
        assertEquals(request.descricao(),item.getDescricao());
    }

    @Test
    void toResponse() {
        ItemRequest request = new ItemRequest("camisa","camisa manga long azul",1l,1l);
        Item item = itemMapper.toModel(request);
        assertNotNull(item);
        assertEquals(request.nome(),item.getNome());
        assertEquals(request.descricao(),item.getDescricao());
        ItemResponse response = itemMapper.toResponse(item);

    }

    @Test
    void updateItem() {
        ItemRequest request = new ItemRequest("camisa","camisa manga long azul",1l,1l);
        Item item = itemMapper.toModel(request);
        assertNotNull(item);
        assertEquals(request.nome(),item.getNome());
        assertEquals(request.descricao(),item.getDescricao());
        ItemUpdateRequest updateRequest = new ItemUpdateRequest("camiseta", "manga curta");
        itemMapper.updateItem(updateRequest,item);
        assertEquals(updateRequest.nome(),item.getNome());
        assertEquals(updateRequest.descricao(),item.getDescricao());
    }
}