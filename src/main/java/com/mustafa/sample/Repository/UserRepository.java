package com.mustafa.sample.Repository;

import com.mustafa.sample.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long>{
    Long id(long id);
    Optional<User> findByUsername(String username);
}
