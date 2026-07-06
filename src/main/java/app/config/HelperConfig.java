package app.config;

import app.helper.*;
import app.helper.impl.CategoriaHelperImpl;
import app.helper.impl.ItemHelperImpl;
import app.helper.impl.PessoaHelperImpl;
import app.helper.impl.ViagemHelperImpl;
import app.repository.CategoriaRepository;
import app.repository.ItemRepository;
import app.repository.PessoaRepository;
import app.repository.ViagemRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HelperConfig {
    @Bean
    CategoriaHelper categoriaHelper(CategoriaRepository categoriaRepository){
        return new CategoriaHelperImpl(categoriaRepository);
    }
    @Bean
    ViagemHelper viagemHelper(ViagemRepository viagemRepository){
        return new ViagemHelperImpl(viagemRepository);
    }
    @Bean
    ItemHelper itemHelper(ItemRepository itemRepository){
        return new ItemHelperImpl(itemRepository);
    }

    @Bean
    PessoaHelper pessoaHelper(PessoaRepository pessoaRepository){
        return new PessoaHelperImpl(pessoaRepository);
    }
}
