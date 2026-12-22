package com.ida.ricette.controller;

import com.ida.ricette.dto.common.ApiResponse;
import com.ida.ricette.dto.request.CategoriaRequest;
import com.ida.ricette.dto.response.CategoriaResponse;
import com.ida.ricette.service.CategoriaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/categoria")
@AllArgsConstructor
public class CategoriaController {

    private CategoriaService categoriaService;

    @PostMapping
    public ResponseEntity<ApiResponse<CategoriaResponse>> crea(@Valid @RequestBody CategoriaRequest categoriaRequest) {
        CategoriaResponse response = categoriaService.crea(categoriaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<CategoriaResponse>>> trovaTutte() {
        List<CategoriaResponse> response = categoriaService.trovaTutte();
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoriaResponse>>> trovaConId(@RequestParam("idList")
                                                                  @Size(min = 1,message = "La richiesta deve contenere almeno un ID")
                                                                  List<UUID> idList){
        List<CategoriaResponse> response = categoriaService.trovaConId(idList);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoriaResponse>> modifica(@PathVariable UUID id, @Valid @RequestBody CategoriaRequest request){
        CategoriaResponse response = categoriaService.modifica(id,request);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancella(@PathVariable UUID id){
        categoriaService.cancella(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
}
