package com.mustafa.sample.controller;

import com.mustafa.sample.DTO.request.TaskRequestDTO;
import com.mustafa.sample.DTO.request.UserRequestDTO;
import com.mustafa.sample.DTO.response.TaskResponseDTO;
import com.mustafa.sample.DTO.response.UserResponseDTO;
import com.mustafa.sample.enums.Status;
import com.mustafa.sample.model.User;
import com.mustafa.sample.service.Taskservice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class Taskcontroller {
    public final Taskservice service;

    public Taskcontroller(Taskservice service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> createNewTask( @RequestBody TaskRequestDTO dto){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        TaskResponseDTO dto1 = service.createNewTask(dto, username);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto1);
    }

    @GetMapping
   public List<TaskResponseDTO>  getAllTask(
           @RequestParam(defaultValue = "0") int page,
           @RequestParam(defaultValue = "5") int size){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return service.getAllTask(page, size, username);
    }


    @GetMapping("/status/{status}")
    public List<TaskResponseDTO> getTaskByStatus(@PathVariable Status status ) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return service.getTaskByStatus(status, username);
    }
    @PutMapping("/{id}")
    public TaskResponseDTO updateTask(@PathVariable Long id,@RequestBody TaskRequestDTO dto){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return service.updateTask(id, dto, username);
    }

    @PatchMapping("/{id}/in-progress")
    public TaskResponseDTO markInProgress(@PathVariable Long id){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return service.markInProgress(id, username);
    }

    @PatchMapping("/{id}/done")
    public TaskResponseDTO markDone(@PathVariable Long id){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return service.markDone(id, username);
    }


    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        service.deleteTask(id, username);
    }
}
