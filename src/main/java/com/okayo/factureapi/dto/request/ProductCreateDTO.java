package com.okayo.factureapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductCreateDTO {
    @NotBlank(message = "Product Name cant not be empty")
    @Size(max = 100  , message = "Product name cant not exceds 100 caracteers")
    private  String  name ;

    @Size(max = 400, message = "Description cant not exced 400 caracteres")

    private  String description ;



}
