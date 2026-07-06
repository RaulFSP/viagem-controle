package app.service;

import app.dto.request.ViagemRequest;
import app.dto.response.ViagemResponse;

public interface ViagemService {

    ViagemResponse createViagem(ViagemRequest request);
    ViagemResponse findById(Long id);

}
