package com.mustafa.sample.Mapper;

import com.mustafa.sample.DTO.request.TaskRequestDTO;
import com.mustafa.sample.DTO.response.TaskResponseDTO;
import com.mustafa.sample.enums.Status;
import com.mustafa.sample.model.Task;

import java.time.LocalDateTime;

public class TaskMapper {
    public static TaskResponseDTO toDTO(Task task){
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setId(task.getId());
        dto.setDescription(task.getDescription());
        dto.setCreatedAT(task.getCreatedAT());
        dto.setUpdatedAT(task.getUpdatedAT());
        dto.setStatus(task.getStatus());
        dto.setUsername(task.getUser().getUsername());
        return dto;
    }
    public static Task toEntity(TaskRequestDTO dto) {
        Task task = new Task();
        task.setDescription(dto.getDescription());
        task.setCreatedAT(LocalDateTime.now());
        task.setUpdatedAT(LocalDateTime.now());
        task.setStatus(Status.TODO);
        return task;
    }
}
