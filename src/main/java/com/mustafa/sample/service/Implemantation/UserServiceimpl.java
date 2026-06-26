package com.mustafa.sample.service.Implemantation;

import com.mustafa.sample.DTO.request.UserRequestDTO;
import com.mustafa.sample.DTO.response.UserResponseDTO;
import com.mustafa.sample.Exception.InvalidRequestException;
import com.mustafa.sample.Exception.UserNotFoundExceptoion;
import com.mustafa.sample.Mapper.UserMapper;
import com.mustafa.sample.Repository.UserRepository;
import com.mustafa.sample.enums.Role;
import com.mustafa.sample.model.User;
import com.mustafa.sample.util.JwtUtil;
import com.mustafa.sample.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class UserServiceimpl implements UserService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public UserServiceimpl(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;

    }

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public UserResponseDTO createNewUser(UserRequestDTO dto) {
        User user = UserMapper.toEntity(dto);
        user.setPassword(encoder.encode(user.getPassword()));
        User savedUser = repo.save(user);
        return UserMapper.toDTO(savedUser);
    }

    @Override
    public List<UserResponseDTO> getAllUser() {
        return repo.findAll()
                .stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        User user = repo.findById(id).orElseThrow(
                () -> new UserNotFoundExceptoion(" user not found with id " + id)
        );
        return UserMapper.toDTO(user);
    }

    @Override
    public UserResponseDTO UpdateUser(Long id, UserRequestDTO dto) {
        User user = repo.findById(id).orElseThrow(
                () -> new InvalidRequestException("user not found by id " + id)
        );
        user.setEmail(dto.getEmail());
        user.setPassword(encoder.encode(dto.getPassword()));
        user.setUsername(dto.getUsername());
        user.setRole(dto.getRole());
        User savedUser = repo.save(user);
        return UserMapper.toDTO(savedUser);
    }

    @Override
    public UserResponseDTO findByUsername(String username) {
        User user = repo.findByUsername(username).orElseThrow(
                () -> new RuntimeException("user not find by username " + username)
        );
        return UserMapper.toDTO(user);
    }

    @Override
    public String verifyUser(UserRequestDTO dto) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getUsername(),dto.getPassword())
        );
        if(auth.isAuthenticated()){
            User user = repo.findByUsername(dto.getUsername()).orElseThrow(
                    ()-> new RuntimeException("username not found ")
            );
            return jwtUtil.generateToken(user);
        }
        return "Invalid username or password";
    }

        @Override
        public void deleteUser(Long id) {
            repo.deleteById(id);
        }
    }



