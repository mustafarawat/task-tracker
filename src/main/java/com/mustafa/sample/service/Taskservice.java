package com.mustafa.sample.service;

import com.mustafa.sample.DTO.request.TaskRequestDTO;
import com.mustafa.sample.DTO.response.TaskResponseDTO;
import com.mustafa.sample.enums.Status;

import java.util.List;

public interface Taskservice {
    TaskResponseDTO createNewTask(TaskRequestDTO dto, String username);
    List<TaskResponseDTO> getAllTask(int page, int size, String username);
    List<TaskResponseDTO> getTaskByStatus(Status status, String username);
    List<TaskResponseDTO> getTaskByUsername(String username);
    TaskResponseDTO updateTask(Long id,TaskRequestDTO dto, String username);
    TaskResponseDTO markInProgress(Long id, String username);
    TaskResponseDTO markDone(Long id, String username);
    void deleteTask(Long id, String username);
}
