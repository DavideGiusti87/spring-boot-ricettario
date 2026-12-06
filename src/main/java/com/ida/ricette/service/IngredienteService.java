package com.ida.ricette.service;

import com.ida.ricette.dto.request.IngredienteRequest;
import com.ida.ricette.dto.response.IngredienteResponse;

import java.util.List;
import java.util.UUID;

public interface IngredienteService {

    IngredienteResponse crea(IngredienteRequest request);

    List<IngredienteResponse> trovaTutti();

    List<IngredienteResponse> trovaConId(List<UUID> idList);

    IngredienteResponse modifica(UUID id, IngredienteRequest request);

    void cancella(UUID id);
}
