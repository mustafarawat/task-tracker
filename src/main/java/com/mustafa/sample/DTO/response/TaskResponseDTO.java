package com.mustafa.sample.DTO.response;

import com.mustafa.sample.enums.Status;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TaskResponseDTO {
    private Long id;
    private String description ;
    private LocalDateTime CreatedAT;
    private LocalDateTime UpdatedAT;
    private Status status ;
    private String username;
}
