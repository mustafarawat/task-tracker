package com.mustafa.sample.model;


import com.mustafa.sample.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name ="users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private long id;
      @Column(unique = true)
      private String email;
      private String username;
      @Enumerated(EnumType.STRING)
      private Role role;
      private String password;
}
