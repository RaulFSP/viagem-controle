@import java.util.List
@import app.dto.response.ViagemResponse
@param List<ViagemResponse> viagens = null

<div class="overflow-x-auto rounded-box border border-base-content/5 bg-base-100">
    <table class="table">

        <thead>
        <tr>
            <th>ID</th>
            <th>Data Ocorrência</th>
            <th>Destino</th>
            <th>Operador</th>
            <th>Concluida</th>
        </tr>
        </thead>
        <tbody>
    @if(viagens != null)
        @for(var v : viagens)
            <tr>
                <td>${v.id()}</td>
                <td>${v.dataOcorrencia().toString()}</td>
                <td>${v.destino().nome()}</td>
                <td>${v.operador().nome()}</td>
                <td>${v.isConcluida()}</td>
            </tr>
        @endfor
        @endif
        </tbody>
    </table>
</div>