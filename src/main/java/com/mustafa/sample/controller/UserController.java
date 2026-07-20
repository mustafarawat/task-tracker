package com.mustafa.sample.controller;

import com.mustafa.sample.DTO.request.UserRequestDTO;
import com.mustafa.sample.DTO.response.UserResponseDTO;
import com.mustafa.sample.model.User;
import com.mustafa.sample.service.Implemantation.UserServiceimpl;
import com.mustafa.sample.service.UserService;
import jakarta.validation.Valid;
import org.hibernate.boot.UnsupportedOrmXsdVersionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    public final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public UserResponseDTO createNewUser( @Valid @RequestBody UserRequestDTO dto){
        return service.createNewUser(dto);
    }

    @PostMapping("/login")
    public String verifyUser( @Valid @RequestBody UserRequestDTO dto){
        return service.verifyUser(dto);
    }

    @GetMapping
    public List<UserResponseDTO> getAllUser(){
        return service.getAllUser();
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUserByid(@Valid @PathVariable Long id ){
        return service.getUserById(id);
    }

    @PutMapping("/{id}")
    public UserResponseDTO UpdateUser(@Valid @PathVariable Long id,  @RequestBody UserRequestDTO dto){
        return service.UpdateUser(id ,dto);
    }

    @GetMapping("/username/{username}")
    public UserResponseDTO findByUsername(@Valid @PathVariable String username){
        return service.findByUsername(username);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        service.deleteUser(id);
    }
}
