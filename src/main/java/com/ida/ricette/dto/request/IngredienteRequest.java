package com.ida.ricette.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record IngredienteRequest(
        @NotBlank(message = "Il nome dell' ingrediente è obbligatorio")
        @Size(max = 255, message = "Il nome dell' ingrediente non può superare 255 caratteri")
        String nome
) {
}
