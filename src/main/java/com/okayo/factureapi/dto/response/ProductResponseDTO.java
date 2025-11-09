package com.okayo.factureapi.dto.response;

import lombok.Data;

import java.util.UUID;

@Data
public class ProductResponseDTO {
    private UUID id;
    private  String  name ;


    private  String description ;


}
