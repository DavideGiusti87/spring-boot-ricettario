package com.ida.ricette.exception;

import com.ida.ricette.dto.common.ApiError;
import com.ida.ricette.dto.common.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;
import java.util.NoSuchElementException;

import static com.ida.ricette.exception.ErrorCode.*;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> gestioneValidazione(MethodArgumentNotValidException ex) {

        List<ApiError.ErrorField> campiErrati = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::toErrorField)
                .toList();

        ApiError errore = new ApiError(ERRORE_VALIDAZIONE, "Alcuni campi non sono validi", campiErrati);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(errore));
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ApiResponse<Void>> gestioneRisorsaNonTrovata(NoSuchElementException ex) {
        ApiError errore = new ApiError(RISORSA_NON_TROVATA, ex.getMessage(), List.of());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.failure(errore));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<Void>> gestisciTipoParametroNonValido(MethodArgumentTypeMismatchException ex) {
        ApiError errore = new ApiError(PARAMETRO_NON_VALIDO, "Il parametro '%s' non è valido".formatted(ex.getName()), List.of());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(errore));
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ApiResponse<Void>> gestisciEndpointNonTrovato(NoResourceFoundException ex) {
        ApiError errore = new ApiError(ENDPOINT_NON_TROVATO, "L'endpoint richiesto non esiste: " + ex.getResourcePath(), List.of());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.failure(errore));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> gestisciBodyNonLegibile(HttpMessageNotReadableException ex) {

        log.error("Corpo della richiesta non leggibile: {}", ex.getMessage());

        ApiError errore = new ApiError(BODY_NON_VALIDO, "Il corpo della richiesta non è un JSON valido oppure non rispetta il formato atteso", List.of());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(errore));
    }

    @ExceptionHandler(DuplicateElementException.class)
    public ResponseEntity<ApiResponse<Void>> gestisciElementoDuplicato(DuplicateElementException ex) {
        ApiError.ErrorField campoErrato = new ApiError.ErrorField(ex.getCampo(), ex.getMessaggioCampo());

        ApiError errore = new ApiError(ELEMENTO_DUPLICATO, ex.getMessage(), List.of(campoErrato));

        return ResponseEntity.status(HttpStatus.CONFLICT).body(ApiResponse.failure(errore));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Void>> gestisciRuntimeException(RuntimeException ex) {
        log.error("Errore a runtime non gestito", ex);

        ApiError errore = new ApiError(ERRORE_INTERNO, ex.getMessage(), List.of());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(errore));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> gestisciErroreGenerico(Exception ex) {
        log.error("Errore non gestito", ex);

        ApiError errore = new ApiError(ERRORE_INTERNO, "Si è verificato un errore interno. Riprova più tardi.", List.of());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.failure(errore));
    }

    private ApiError.ErrorField toErrorField(FieldError fieldError) {
        return new ApiError.ErrorField(fieldError.getField(), fieldError.getDefaultMessage());
    }
}
