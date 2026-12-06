package com.ida.ricette.dto.response;

import java.util.UUID;

public record CategoriaResponse(
        UUID id,
        String nome,
        String descrizione
) {
}
