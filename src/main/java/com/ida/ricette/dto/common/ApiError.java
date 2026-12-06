package com.ida.ricette.dto.common;

import com.ida.ricette.exception.ErrorCode;

import java.util.List;

public record ApiError(
        ErrorCode codice,
        String messaggio,
        List<ErrorField> campiErrati
) {
    public record ErrorField(
            String campo,
            String messaggio
    ){}
}
