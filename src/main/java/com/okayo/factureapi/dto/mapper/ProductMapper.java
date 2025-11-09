package com.okayo.factureapi.dto.mapper;

import com.okayo.factureapi.dto.request.ProductCreateDTO;
import com.okayo.factureapi.dto.response.ProductResponseDTO;
import com.okayo.factureapi.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper  {
    Product toEntity(ProductCreateDTO productCreateDTO);
    ProductResponseDTO toResponseDTO(Product product);
}
