package com.ida.ricette.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaRequest(
        @NotBlank(message = "Il nome della categoria è obbligatorio")
        @Size(max = 255, message = "Il nome della categoria non può superare 255 caratteri")
        String nome,

        @Size(max = 1000, message = "La descrizione non può superare 1000 caratteri")
        String descrizione
) {
}
