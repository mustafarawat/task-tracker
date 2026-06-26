package com.mustafa.sample.Mapper;

import com.mustafa.sample.DTO.request.UserRequestDTO;
import com.mustafa.sample.DTO.response.UserResponseDTO;
import com.mustafa.sample.enums.Role;
import com.mustafa.sample.model.User;

public class UserMapper {
    public static  UserResponseDTO toDTO(User user){
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        dto.setRole(user.getRole());
        return dto;
    }

    public static User toEntity(UserRequestDTO dto){
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setUsername(dto.getUsername());
        user.setRole(dto.getRole());
        return user;
    }
}
