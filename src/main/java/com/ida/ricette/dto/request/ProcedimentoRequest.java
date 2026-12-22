package com.ida.ricette.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProcedimentoRequest(
        @Positive(message = "L'ordinamento non può essere negativo")
        Integer ordine,
        String descrizioneOriginale
) {}
