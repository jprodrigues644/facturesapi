package com.okayo.factureapi.service.impl;

import com.okayo.factureapi.dto.mapper.ProductMapper;
import com.okayo.factureapi.dto.mapper.TVARateMapper;
import com.okayo.factureapi.dto.mapper.UserMapper;
import com.okayo.factureapi.dto.request.ProductCreateDTO;
import com.okayo.factureapi.dto.request.TVARateCreateDTO;
import com.okayo.factureapi.dto.request.UserCreateDTO;
import com.okayo.factureapi.dto.response.ProductResponseDTO;
import com.okayo.factureapi.dto.response.TVARateResponseDTO;
import com.okayo.factureapi.dto.response.UserResponseDTO;
import com.okayo.factureapi.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {



        private final UserService userService;

        private  final ProductService productService;


        private final TVARateService tvaRateService;


        private final ProductTVARateService productTVARateService;


        private final UserMapper userMapper;


        private final ProductMapper productMapper;

        private final TVARateMapper tvaRateMapper;


        //USERS
        public List<UserResponseDTO> getAllUsers() {
            return userService.getAllUsers() ;
        }



        public UserResponseDTO createUser(UserCreateDTO userCreateDTO) {
            return userService.createUser(userCreateDTO);
        }


        // PRODUCTS
        public List<ProductResponseDTO> getAllProducts() {
            return productService.getAllProducts();
        }

        public ProductResponseDTO createProduct(ProductCreateDTO productCreateDTO) {
            return productService.createProduct(productCreateDTO);
        }


        // TVA RATES
        public List<TVARateResponseDTO> getAllTVARates() {
            return tvaRateService.getAllTVARates();
        }

        public TVARateResponseDTO createTVARate(TVARateCreateDTO tvaRateCreateDTO) {
            return tvaRateService.createTVARate(tvaRateCreateDTO);
        }

        public TVARateResponseDTO updateTVARate(UUID tvaRateId, TVARateCreateDTO tvaRateDTO) {
             return tvaRateService.updateTVARate(tvaRateId, tvaRateDTO);
          }



        public void assignTVARateToProduct(UUID productId, UUID tvaRateId, LocalDate startDate) {
            productTVARateService.assignTVARateToProduct(productId, tvaRateId, startDate);
        }

        //  HELPER GETTERS
        public String getCurrentProductTVARate(UUID productId) {
            return  productTVARateService.getCurrentProductVATRate(productId) + "%";
        }
}

