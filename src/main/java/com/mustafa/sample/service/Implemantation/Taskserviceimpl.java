package com.mustafa.sample.service.Implemantation;

import com.mustafa.sample.DTO.request.TaskRequestDTO;
import com.mustafa.sample.DTO.response.TaskResponseDTO;
import com.mustafa.sample.Mapper.TaskMapper;
import com.mustafa.sample.Repository.TaskRepository;
import com.mustafa.sample.enums.Status;
import com.mustafa.sample.model.Task;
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

    public Taskserviceimpl(TaskRepository repo) {
        this.repo = repo;
    }

    @Override
    public TaskResponseDTO createNewTask(TaskRequestDTO dto) {
        Task task = TaskMapper.toEntity(dto);
        Task SavedTask = repo.save(task);
        return TaskMapper.toDTO(SavedTask);
    }

    @Override
    public List<TaskResponseDTO> getAllTask(int page ,int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Task> record = repo.findAll(pageable);
        return record
                .stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskResponseDTO> getTaskByStatus(Status status){
        return repo.findByStatus(status)
                .stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
    }
    @Override
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO dto) {
        Task task = repo.findById(id).orElseThrow(
                ()->new RuntimeException("id not found "+id)
        );
        task.setDescription(dto.getDescription());
        task.setStatus(Status.TODO);
        task.setCreatedAT(LocalDateTime.now());
        task.setUpdatedAT(LocalDateTime.now());
        Task SavedTask = repo.save(task);
        return TaskMapper.toDTO(SavedTask);
    }

    @Override
    public TaskResponseDTO markInProgress(Long id) {
        Task task = repo.findById(id).orElseThrow(
                ()->new RuntimeException("Task not found by id"+id)
        );
        task.setStatus(Status.IN_PROGRESS);
        task.setUpdatedAT(LocalDateTime.now());
        Task savedTask = repo.save(task);
        return TaskMapper.toDTO(savedTask);
    }

    @Override
    public TaskResponseDTO markDone(Long id) {
        Task task = repo.findById(id).orElseThrow(
                ()->new RuntimeException("Task not found by id"+id)
        );
        task.setStatus(Status.DONE);
        task.setUpdatedAT(LocalDateTime.now());
        Task savedTask = repo.save(task);
        return TaskMapper.toDTO(savedTask);
    }


    @Override
    public void  deleteTask(Long id) {
        repo.deleteById(id);
    }
}
