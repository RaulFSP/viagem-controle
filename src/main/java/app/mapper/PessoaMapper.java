package app.mapper;

import app.dto.request.PessoaRequest;
import app.dto.response.PessoaResponse;
import app.model.Pessoa;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring" )
public interface PessoaMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "natureza", source = "naturezaPessoa")
    Pessoa toModel(PessoaRequest request);
    @Mapping(source = "natureza", target = "naturezaPessoa")
    PessoaResponse toResponse(Pessoa pessoa);
}
