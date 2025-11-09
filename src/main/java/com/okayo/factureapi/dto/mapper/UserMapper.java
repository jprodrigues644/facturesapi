package com.okayo.factureapi.dto.mapper;

import com.okayo.factureapi.dto.request.UserCreateDTO;
import com.okayo.factureapi.dto.response.UserResponseDTO;
import com.okayo.factureapi.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserCreateDTO userCreateDTO);
    UserResponseDTO toResponseDTO(User user);
}
