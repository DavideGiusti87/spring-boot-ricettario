package com.ida.ricette.service;

import com.ida.ricette.dto.request.CategoriaRequest;
import com.ida.ricette.dto.response.CategoriaResponse;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.UUID;

public interface CategoriaService {

    CategoriaResponse crea(CategoriaRequest request);

    List<CategoriaResponse> trovaTutte();

    List<CategoriaResponse> trovaConId(List<UUID> idList);

    CategoriaResponse modifica(UUID id, CategoriaRequest request);

    void cancella(UUID id);
}
