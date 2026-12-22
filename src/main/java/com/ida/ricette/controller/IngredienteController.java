package com.ida.ricette.controller;

import com.ida.ricette.dto.common.ApiResponse;
import com.ida.ricette.dto.request.IngredienteRequest;
import com.ida.ricette.dto.response.IngredienteResponse;
import com.ida.ricette.service.IngredienteService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/ingrediente")
@AllArgsConstructor
public class IngredienteController {

    private IngredienteService ingredienteService;

    @PostMapping
    public ResponseEntity<ApiResponse<IngredienteResponse>> crea(@Valid @RequestBody IngredienteRequest ingredienteRequest) {
        IngredienteResponse response = ingredienteService.crea(ingredienteRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<IngredienteResponse>>> trovaTutte() {
        List<IngredienteResponse> response = ingredienteService.trovaTutti();
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<IngredienteResponse>>> trovaConId(@RequestParam("idList")
                                                                  @Size(min = 1,message = "La richiesta deve contenere almeno un ID")
                                                                  List<UUID> idList){
        List<IngredienteResponse> response = ingredienteService.trovaConId(idList);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<IngredienteResponse>> modifica(@PathVariable UUID id, @Valid @RequestBody IngredienteRequest request){
        IngredienteResponse response = ingredienteService.modifica(id,request);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancella(@PathVariable UUID id){
        ingredienteService.cancella(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
}
