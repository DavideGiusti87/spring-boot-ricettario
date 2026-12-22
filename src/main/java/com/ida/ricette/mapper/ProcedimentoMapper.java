package com.ida.ricette.mapper;

import com.ida.ricette.dto.request.ProcedimentoRequest;
import com.ida.ricette.model.Procedimento;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface ProcedimentoMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "ricetta", ignore = true)
    @Mapping(target = "ordine", ignore = true)
    Procedimento toEntity(ProcedimentoRequest procedimentoRequest);
}
