package com.ida.ricette.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record RicettaIngredienteRequest(
        @NotBlank(message = "L'ingrediente è necessario")
        UUID idIngrediente,
        String descrizioneOriginale,
        @Positive(message = "La quantità deve essere maggiore di zero")
        BigDecimal quantita,
        String unitaMisura,
        String noteOriginali
) {}
