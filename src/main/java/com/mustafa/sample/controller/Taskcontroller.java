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
        TaskResponseDTO dto1 = service.createNewTask(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto1);
    }

    @GetMapping
   public List<TaskResponseDTO>  getAllTask(
           @RequestParam(defaultValue = "0") int page,
           @RequestParam(defaultValue = "5") int size){
        return service.getAllTask(page,size);
    }


    @GetMapping("/status/{status}")
    public List<TaskResponseDTO> getTaskByStatus(@PathVariable Status status ) {
        return service.getTaskByStatus(status);
    }

    @PutMapping("/{id}")
    public TaskResponseDTO updateTask(@PathVariable Long id,@RequestBody TaskRequestDTO dto){
        return service.updateTask(id,dto);
    }

    @PatchMapping("/{id}/in-progress")
    public TaskResponseDTO markInProgress(@PathVariable Long id){
        return service.markInProgress(id);
    }

    @PatchMapping("/{id}/done")
    public TaskResponseDTO markDone(@PathVariable Long id){
        return service.markDone(id);
    }


    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
        service.deleteTask(id);
    }
}
