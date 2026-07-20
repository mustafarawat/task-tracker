package com.mustafa.sample.service.Implemantation;

import com.mustafa.sample.DTO.request.TaskRequestDTO;
import com.mustafa.sample.DTO.response.TaskResponseDTO;
import com.mustafa.sample.Mapper.TaskMapper;
import com.mustafa.sample.Repository.TaskRepository;
import com.mustafa.sample.Repository.UserRepository;
import com.mustafa.sample.enums.Status;
import com.mustafa.sample.model.Task;
import com.mustafa.sample.model.User;
import com.mustafa.sample.service.Taskservice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class Taskserviceimpl implements Taskservice {
    public final TaskRepository repo;
    public final UserRepository uRepo;

    public Taskserviceimpl(TaskRepository repo, UserRepository uRepo) {
        this.repo = repo;
        this.uRepo = uRepo;
    }

    @Override
    public TaskResponseDTO createNewTask(TaskRequestDTO dto, String username) {
        User user = uRepo.findByUsername(username).orElseThrow(
                () -> new RuntimeException("User not found")
        );
        Task task = TaskMapper.toEntity(dto);
        task.setUser(user);
        Task SavedTask = repo.save(task);
        return TaskMapper.toDTO(SavedTask);
    }

    @Override
    public List<TaskResponseDTO> getAllTask(int page, int size, String username) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Task> record = repo.findByUserUsername(username, pageable);
        return record
                .stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskResponseDTO> getTaskByStatus(Status status, String username){
        return repo.findByUserUsernameAndStatus(username, status)
                .stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskResponseDTO> getTaskByUsername(String username) {
        return repo.findByUserUsername(username)
                .stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
    }


    @Override
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO dto, String username) {
        Task task = repo.findByIdAndUserUsername(id, username).orElseThrow(
                ()->new RuntimeException("Task not found")
        );
        task.setDescription(dto.getDescription());
        task.setUpdatedAT(LocalDateTime.now());
        Task SavedTask = repo.save(task);
        return TaskMapper.toDTO(SavedTask);
    }

    @Override
    public TaskResponseDTO markInProgress(Long id, String username) {
        Task task = repo.findByIdAndUserUsername(id, username).orElseThrow(
                ()->new RuntimeException("Task not found")
        );
        task.setStatus(Status.IN_PROGRESS);
        task.setUpdatedAT(LocalDateTime.now());
        Task savedTask = repo.save(task);
        return TaskMapper.toDTO(savedTask);
    }

    @Override
    public TaskResponseDTO markDone(Long id, String username) {
        Task task = repo.findByIdAndUserUsername(id, username).orElseThrow(
                ()->new RuntimeException("Task not found")
        );
        task.setStatus(Status.DONE);
        task.setUpdatedAT(LocalDateTime.now());
        Task savedTask = repo.save(task);
        return TaskMapper.toDTO(savedTask);
    }


    @Override
    public void  deleteTask(Long id, String username) {
        Task task = repo.findByIdAndUserUsername(id, username).orElseThrow(
                ()->new RuntimeException("Task not found")
        );
        repo.delete(task);
    }
}
