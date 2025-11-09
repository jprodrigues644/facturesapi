package com.okayo.factureapi.service.impl;

import com.okayo.factureapi.dto.mapper.ProductMapper;
import com.okayo.factureapi.dto.request.ProductCreateDTO;
import com.okayo.factureapi.dto.response.ProductResponseDTO;
import com.okayo.factureapi.model.Product;
import com.okayo.factureapi.repository.ProductRepository;
import com.okayo.factureapi.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository ;
    @Autowired
    private ProductMapper productMapper;

    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponseDTO)
                .collect(Collectors.toList());

    }

    public ProductResponseDTO getProductById (UUID id) {
        Product product  =  productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product Not Found"));
        return productMapper.toResponseDTO(product);


    }

    public  ProductResponseDTO createProduct(ProductCreateDTO productCreateDTO)  {
        Product product = productMapper.toEntity(productCreateDTO);
        Product savedProduct = productRepository.save(product);
        return productMapper.toResponseDTO(savedProduct);
    }

    public  ProductResponseDTO updateProduct(UUID id , ProductCreateDTO productCreateDTO)  {

        Product product  =  productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product Not Found"));
        product.setName(productCreateDTO.getName());
        product.setDescription(productCreateDTO.getDescription());
        Product updatedProduct = productRepository.save(product);
        return productMapper.toResponseDTO(updatedProduct);
    }

    public void deleteProduct(UUID id) {
        productRepository.deleteById(id);
    }

    public List<ProductResponseDTO> searchProductsByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(productMapper::toResponseDTO)
                .collect(Collectors.toList());
    }


    public List<ProductResponseDTO> searchProductsByNameLimited(String name, int limit) {
        Pageable pageable = PageRequest.of(0, limit, Sort.by("name").ascending());
        return productRepository.searchLimited(name, pageable)
                .stream()
                .map(productMapper::toResponseDTO)
                .collect(Collectors.toList());
    }


}
