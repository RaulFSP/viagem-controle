package app.config;

import app.helper.CategoriaHelper;
import app.helper.ItemHelper;
import app.service.PessoaService;
import app.helper.ViagemHelper;
import app.mapper.CategoriaMapper;
import app.mapper.ItemMapper;
import app.repository.ItemRepository;
import app.service.CategoriaService;
import app.service.ItemService;
import app.service.impl.CategoriaServiceImpl;
import app.service.impl.ItemServiceImpl;
import app.service.impl.PessoaServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {
    @Bean
    CategoriaService categoriaService(CategoriaHelper helper, CategoriaMapper mapper) {
        return new CategoriaServiceImpl(helper, mapper);
    }

    @Bean
    ItemService itemService(ItemRepository itemRepository,
                            ItemMapper itemMapper,
                            ItemHelper itemHelper,
                            CategoriaHelper categoriaHelper,
                            ViagemHelper viagemHelper) {
        return new ItemServiceImpl(itemRepository, itemMapper, itemHelper, categoriaHelper, viagemHelper);
    }

    @Bean
    PessoaService pessoaService() {
        return new PessoaServiceImpl();
    }
}
