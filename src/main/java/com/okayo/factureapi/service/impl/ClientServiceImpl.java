package com.okayo.factureapi.service.impl;

import com.okayo.factureapi.dto.mapper.ClientMapper;
import com.okayo.factureapi.dto.request.ClientCreateDTO;
import com.okayo.factureapi.dto.response.ClientResponseDTO;
import com.okayo.factureapi.model.Client;
import com.okayo.factureapi.repository.ClientRepository;
import com.okayo.factureapi.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {



    private final ClientRepository clientRepository ;
    private final ClientMapper clientMapper ;

    public List<ClientResponseDTO> getAllClients() {
       return clientRepository.findAll()
               .stream()
               .map(clientMapper ::toResponseDTO)
               .collect(Collectors.toList());
    }


    public ClientResponseDTO getClientByid(UUID id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Client Not Found"));

        return clientMapper.toResponseDTO(client);
    }


    public ClientResponseDTO updateClient(UUID id, ClientCreateDTO clientCreateDTO) {
        Client client = clientRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Client Not Found"));
        client.setName(clientCreateDTO.getName());
        client.setAddress(clientCreateDTO.getAddress());
        client.setClientCode(clientCreateDTO.getClientCode());
        Client updatedClient = clientRepository.save(client);
        return clientMapper.toResponseDTO(updatedClient);

    }

    public List<ClientResponseDTO> searchClientsByName(String name) {
        return clientRepository.findByNomContainingIgnoreCase(name)
                .stream()
                .map(clientMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
    public ClientResponseDTO getClientByCode(String clientCode) {
        return clientRepository.findByClientCodeIgnoreCase(clientCode)
                .map(clientMapper::toResponseDTO)
                .orElseThrow(() -> new RuntimeException("Client Not Found : " + clientCode));
    }




    public void deleteClient(UUID id) {
        clientRepository.deleteById(id);
    }
}
