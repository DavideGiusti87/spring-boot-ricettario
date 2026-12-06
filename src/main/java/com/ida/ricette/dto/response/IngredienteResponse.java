package com.ida.ricette.dto.response;

import java.util.UUID;

public record IngredienteResponse(
        UUID id,
        String nome
) {
}
