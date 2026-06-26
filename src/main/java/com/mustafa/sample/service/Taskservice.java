package com.mustafa.sample.service;

import com.mustafa.sample.DTO.request.TaskRequestDTO;
import com.mustafa.sample.DTO.response.TaskResponseDTO;
import com.mustafa.sample.enums.Status;

import java.util.List;

public interface Taskservice {
    TaskResponseDTO createNewTask(TaskRequestDTO dto);
    List<TaskResponseDTO> getAllTask(int page,int size);
    List<TaskResponseDTO> getTaskByStatus(Status status);
    TaskResponseDTO updateTask(Long id,TaskRequestDTO dto);
    TaskResponseDTO markInProgress(Long id);
    TaskResponseDTO markDone(Long id );
    void deleteTask(Long id );
}
