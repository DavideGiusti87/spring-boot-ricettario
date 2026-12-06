package com.ida.ricette.mapper;

import com.ida.ricette.dto.request.CategoriaRequest;
import com.ida.ricette.dto.response.CategoriaResponse;
import com.ida.ricette.model.Categoria;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface CategoriaMapper {

    @Mapping(
            target = "nome",
            source = "nome",
            qualifiedByName = "capitalizzaNomeCategoria"
    )
    @Mapping(target = "id", ignore = true)
    Categoria toEntity(CategoriaRequest request);
    CategoriaResponse toResponse(Categoria categoria);
    List<CategoriaResponse> toResponseList(List<Categoria> categorie);


    @Named("capitalizzaNomeCategoria")
    default String capitalizzaNomeCategoria(String nome) {
        String nomePulito = nome.strip();
        return nomePulito.substring(0, 1).toUpperCase() + nomePulito.substring(1).toLowerCase();
    }


}
