package com.mustafa.sample.service.Security;

import com.mustafa.sample.Exception.UserNotFoundExceptoion;
import com.mustafa.sample.Repository.UserRepository;
import com.mustafa.sample.model.User;
import lombok.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {
    public final UserRepository repo;

    public CustomUserDetailService(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        User user = repo.findByUsername(username).orElseThrow(
                ()->new UserNotFoundExceptoion("user not found by the username" + username)
        );
        return org.springframework.security.core.userdetails.User
                .builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .build();
    }
}
