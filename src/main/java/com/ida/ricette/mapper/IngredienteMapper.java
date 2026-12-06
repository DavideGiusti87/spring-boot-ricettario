package com.ida.ricette.mapper;

import com.ida.ricette.dto.request.CategoriaRequest;
import com.ida.ricette.dto.request.IngredienteRequest;
import com.ida.ricette.dto.response.CategoriaResponse;
import com.ida.ricette.dto.response.IngredienteResponse;
import com.ida.ricette.model.Categoria;
import com.ida.ricette.model.Ingrediente;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface IngredienteMapper {

    @Mapping(
            target = "nome",
            source = "nome",
            qualifiedByName = "capitalizzaNomeIngrediente"
    )
    @Mapping(target = "id", ignore = true)
    Ingrediente toEntity(IngredienteRequest request);
    IngredienteResponse toResponse(Ingrediente ingrediente);
    List<IngredienteResponse> toResponseList(List<Ingrediente> ingredienti);


    @Named("capitalizzaNomeIngrediente")
    default String capitalizzaNomeIngrediente(String nome) {
        String nomePulito = nome.strip();
        return nomePulito.substring(0, 1).toUpperCase() + nomePulito.substring(1).toLowerCase();
    }


}
