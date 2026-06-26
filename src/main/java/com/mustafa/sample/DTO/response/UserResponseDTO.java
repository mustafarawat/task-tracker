package com.mustafa.sample.DTO.response;


import com.mustafa.sample.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {
//    private String jwt;
    private Long id;
    private String email;
    private String username;
    private Role role;

//    public UserResponseDTO(String token, long id) {
//    }
}
