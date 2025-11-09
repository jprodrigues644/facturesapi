package com.okayo.factureapi.dto.response;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.UUID;

@Data
public class ClientResponseDTO {
    private UUID id;
    private String name;
    private  String address;
    private String clientCode ;

}
