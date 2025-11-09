package com.okayo.factureapi.service;

import com.okayo.factureapi.dto.mapper.UserMapper;
import com.okayo.factureapi.dto.request.UserCreateDTO;
import com.okayo.factureapi.dto.response.UserResponseDTO;
import com.okayo.factureapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public interface UserService {
     List<UserResponseDTO> getAllUsers();

     UserResponseDTO getUserById(UUID id);

     UserResponseDTO createUser(UserCreateDTO userCreateDTO);

     UserResponseDTO updateUser(UUID id, UserCreateDTO userDTO);
     void deleteUser(UUID id);

//
 }
