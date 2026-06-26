package com.mustafa.sample.DTO.request;


import com.mustafa.sample.enums.Role;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDTO {
    private String email;
    private String password;
    @NotBlank(message = "username cannot be empty")
    private String username;
    private Role role;
}
