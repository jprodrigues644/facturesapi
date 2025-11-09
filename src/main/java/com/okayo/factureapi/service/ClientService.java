package com.okayo.factureapi.service;

import com.okayo.factureapi.dto.request.ClientCreateDTO;
import com.okayo.factureapi.dto.response.ClientResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


public interface ClientService {
    List<ClientResponseDTO> getAllClients();

    ClientResponseDTO getClientByid(UUID id);

    ClientResponseDTO updateClient(UUID id, ClientCreateDTO clientCreateDTO);

    List<ClientResponseDTO> searchClientsByName(String name);

    ClientResponseDTO getClientByCode(String clientCode);

    void deleteClient(UUID id);
}
