package com.ida.ricette.mapper;

import com.ida.ricette.dto.request.RicettaIngredienteRequest;
import com.ida.ricette.model.RicettaIngrediente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface RicettaIngredienteMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "ricetta", ignore = true)
    @Mapping(target = "descrizioneOriginale", ignore = true)
    @Mapping(target = "quantita", ignore = true)
    @Mapping(target = "quantitaOriginale", ignore = true)
    @Mapping(target = "unitaMisura", ignore = true)
    @Mapping(target = "noteOriginali", ignore = true)
    @Mapping(target = "ordine", ignore = true)
    RicettaIngrediente toEntity(RicettaIngredienteRequest ricettaIngredienteRequest);
}
