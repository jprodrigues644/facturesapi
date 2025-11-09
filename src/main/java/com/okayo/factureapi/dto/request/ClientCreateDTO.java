package com.okayo.factureapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ClientCreateDTO {
    @NotBlank (message = " Client name can't not be empty ")
    @Size(max = 100,  message =" The name cant not exceds 100 caracters")
    private String name;

    @NotBlank(message = " Address Can't be empty")
    private  String address;

    @NotBlank
    private String clientCode ;





}
