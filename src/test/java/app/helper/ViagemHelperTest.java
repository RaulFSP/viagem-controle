package app.helper;

import app.dto.request.PessoaRequest;
import app.dto.request.ViagemRequest;
import app.model.Viagem;
import app.model.enums.NaturezaViagem;
import app.service.PessoaService;
import app.service.ViagemService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ViagemHelperTest {

    @Autowired
    private ViagemService viagemService;
    @Autowired
    private PessoaService pessoaService;

    @Test
    void findById() {

        ViagemRequest request = new ViagemRequest(LocalDate.now(), 1l, 2l, NaturezaViagem.COLETA);

    }

    @Test
    void existsById() {
    }
}