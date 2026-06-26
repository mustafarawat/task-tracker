package com.mustafa.sample.config;

import com.mustafa.sample.Repository.UserRepository;
import com.mustafa.sample.enums.Role;
import com.mustafa.sample.model.User;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataIntializer {
    @Bean
    public CommandLineRunner init(UserRepository repo , PasswordEncoder encoder)throws Exception{
        return args -> {
          if (repo.findByUsername("admin").isEmpty()){
              User user  = new User();
              user.setUsername("admin");
              user.setPassword(encoder.encode("admin123"));
              user.setRole(Role.ADMIN);
              repo.save(user);
              System.out.println("user created successfully :-) ");
          }
        };
    }
}
