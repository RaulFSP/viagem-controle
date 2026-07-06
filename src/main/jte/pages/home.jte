@import app.dto.request.FormNome
@import java.util.List
@import app.dto.request.FormNome
@param FormNome formNome
@param List<FormNome> nomes

@template.layout.default(
title="Home",
content=@`

<div class="container bg-gray-100 mx-auto my-10 rounded">
    <h1>Viagens Recentes</h1>
    @template.components.viagem.ViagemTable()
</div>


`
)
