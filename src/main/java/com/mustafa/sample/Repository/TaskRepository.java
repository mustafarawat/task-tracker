package com.mustafa.sample.Repository;

import com.mustafa.sample.enums.Status;
import com.mustafa.sample.model.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long>{
    List<Task> findByStatus(Status status);
    List<Task> findByUserUsername(String username);
    Page<Task> findByUserUsername(String username, Pageable pageable);
    List<Task> findByUserUsernameAndStatus(String username, Status status);
    Optional<Task> findByIdAndUserUsername(Long id, String username);
}
