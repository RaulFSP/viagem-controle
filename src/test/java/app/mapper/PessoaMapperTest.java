package app.mapper;

import app.dto.request.PessoaRequest;
import app.dto.response.PessoaResponse;
import app.model.Pessoa;
import app.model.enums.NaturezaPessoa;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PessoaMapperTest {

    @Autowired
    private PessoaMapper pessoaMapper;

    @Test
    void toModel() {
        PessoaRequest request = new PessoaRequest("fulano", NaturezaPessoa.FISICA);
        Pessoa pessoa = pessoaMapper.toModel(request);
        assertEquals(request.nome(),pessoa.getNome());
        assertEquals(request.naturezaPessoa(),pessoa.getNatureza());
    }

    @Test
    void toResponse() {
        Pessoa pessoa = new Pessoa("empresa",NaturezaPessoa.JURIDICA);
        pessoa.setId(1l);
        PessoaResponse response = pessoaMapper.toResponse(pessoa);
        assertEquals(pessoa.getId(),response.id());
        assertEquals(pessoa.getNome(),response.nome());
        assertEquals(pessoa.getNatureza(),response.naturezaPessoa());
    }
}