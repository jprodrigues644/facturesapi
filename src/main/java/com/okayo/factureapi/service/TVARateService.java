package com.okayo.factureapi.service;

import com.okayo.factureapi.dto.request.TVARateCreateDTO;
import com.okayo.factureapi.dto.response.TVARateResponseDTO;

import java.util.List;
import java.util.UUID;

public interface TVARateService {

    List<TVARateResponseDTO> getAllTVARates();

    TVARateResponseDTO getTVARateById(UUID id);

    TVARateResponseDTO createTVARate(TVARateCreateDTO tvaRateDTO);

    TVARateResponseDTO updateTVARate(UUID id, TVARateCreateDTO tvaRateDTO);

    void deleteTVARate(UUID id);
}





