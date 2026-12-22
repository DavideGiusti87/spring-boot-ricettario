package com.ida.ricette.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.UUID;

public record RicettaRequest(
        UUID idCategoria,
        @Size(max = 250)
        String titoloOriginale,
        Integer porzioni,
        String tempoPreparazioneOriginale,
        String tempoCotturaOriginale,
        String metodoCotturaOriginale,
        String temperaturaOriginale,
        String noteOriginali,
        String fonteOriginale,
        List<RicettaIngredienteRequest> ricettaIngrediente,
        List<ProcedimentoRequest> procedimento

) {
}
