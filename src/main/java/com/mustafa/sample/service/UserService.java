package com.mustafa.sample.service;

import com.mustafa.sample.DTO.request.UserRequestDTO;
import com.mustafa.sample.DTO.response.UserResponseDTO;
import com.mustafa.sample.model.User;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface UserService {
    UserResponseDTO createNewUser(UserRequestDTO dto);
    List<UserResponseDTO> getAllUser();
    UserResponseDTO getUserById(Long id);
    UserResponseDTO UpdateUser(Long id , UserRequestDTO dto);
    UserResponseDTO findByUsername(String username);
    String verifyUser(UserRequestDTO dto);
    void deleteUser(Long id );
}
