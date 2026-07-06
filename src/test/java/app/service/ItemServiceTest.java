package app.service;

import app.dto.request.ItemRequest;
import app.dto.response.ItemResponse;
import app.model.Viagem;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ItemServiceTest {

    @Autowired
    private ItemService itemService;




    @Test
    void createItem() {



        ItemRequest request = new ItemRequest("camisa","camisa manga long azul",1l,1l);
        ItemResponse response = itemService.createItem(request);

    }

    @Test
    void updateItem() {
    }

    @Test
    void deletebyId() {
    }

    @Test
    void findById() {
    }

    @Test
    void findAll() {
    }
}