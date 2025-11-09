package com.okayo.factureapi.service;

import com.okayo.factureapi.dto.request.ProductCreateDTO;
import com.okayo.factureapi.dto.response.ProductResponseDTO;

import java.util.List;
import java.util.UUID;

public interface ProductService {
     List<ProductResponseDTO> getAllProducts();

     ProductResponseDTO getProductById(UUID id);

     ProductResponseDTO createProduct(ProductCreateDTO productCreateDTO);

     ProductResponseDTO updateProduct(UUID id, ProductCreateDTO productCreateDTO);

     void deleteProduct(UUID id);

     List<ProductResponseDTO> searchProductsByName(String name);

     List<ProductResponseDTO> searchProductsByNameLimited(String name, int limit);

}
