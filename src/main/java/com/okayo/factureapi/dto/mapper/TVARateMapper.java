package com.okayo.factureapi.dto.mapper;

import com.okayo.factureapi.dto.request.TVARateCreateDTO;
import com.okayo.factureapi.dto.response.TVARateResponseDTO;
import com.okayo.factureapi.model.TVARate;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TVARateMapper {
    TVARate toEntity(TVARateCreateDTO tvaRateCreateDTO);
    TVARateResponseDTO toResponseDTO(TVARate tvaRate);

}
