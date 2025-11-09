package com.okayo.factureapi.dto.mapper;

import com.okayo.factureapi.dto.request.ClientCreateDTO;
import com.okayo.factureapi.dto.response.ClientResponseDTO;
import com.okayo.factureapi.model.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    Client  toEntity (ClientCreateDTO clientCreateDTO);
    ClientResponseDTO toResponseDTO(Client client);

}

