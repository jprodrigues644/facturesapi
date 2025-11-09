package com.okayo.factureapi.service.impl;

import com.okayo.factureapi.dto.mapper.TVARateMapper;
import com.okayo.factureapi.dto.request.TVARateCreateDTO;
import com.okayo.factureapi.dto.response.TVARateResponseDTO;
import com.okayo.factureapi.model.TVARate;
import com.okayo.factureapi.repository.TVARateRepository;
import com.okayo.factureapi.service.TVARateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TVARateServiceImpl implements TVARateService {
    private final TVARateRepository tvaRateRepository;


    private final TVARateMapper tvaRateMapper;

    public List<TVARateResponseDTO> getAllTVARates() {
        return tvaRateRepository.findAll()
                .stream()
                .map(tvaRateMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public TVARateResponseDTO getTVARateById(UUID id) {
        TVARate tvaRate = tvaRateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tva Rate Not Found"));
        return tvaRateMapper.toResponseDTO(tvaRate);
    }

    public TVARateResponseDTO createTVARate(TVARateCreateDTO tvaRateDTO) {
        TVARate tvaRate = tvaRateMapper.toEntity(tvaRateDTO);
        TVARate savedTVARate = tvaRateRepository.save(tvaRate);
        return tvaRateMapper.toResponseDTO(savedTVARate);
    }

    public TVARateResponseDTO updateTVARate(UUID id, TVARateCreateDTO tvaRateDTO) {
        TVARate tvaRate = tvaRateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rate not found"));
        tvaRate.setRate(tvaRateDTO.getRate());
        tvaRate.setDescription(tvaRateDTO.getDescription());
        TVARate updatedTVARate = tvaRateRepository.save(tvaRate);
        return tvaRateMapper.toResponseDTO(updatedTVARate);
    }

    public void deleteTVARate(UUID id) {
        tvaRateRepository.deleteById(id);
    }

}

