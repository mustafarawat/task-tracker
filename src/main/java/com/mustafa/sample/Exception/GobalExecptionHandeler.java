package com.mustafa.sample.Exception;


import com.mustafa.sample.enums.Status;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class GobalExecptionHandeler {
    @ExceptionHandler(UserNotFoundExceptoion.class)
    public Map<String, Object> handleUserNotFoundException(UserNotFoundExceptoion exception) {
        Map<String, Object> error = new HashMap<>();
        error.put("message", exception.getMessage());
        error.put("Status", HttpStatus.NOT_FOUND);
        error.put("Timestamp", LocalDateTime.now());
        return error;
    }
    @ExceptionHandler(InvalidRequestException.class)
    public Map<String, Object> handleInvalidRequestException(InvalidRequestException exception) {
        Map<String, Object> error = new HashMap<>();
        error.put("message", exception.getMessage());
        error.put("Status", HttpStatus.BAD_REQUEST);
        error.put("Timestamp", LocalDateTime.now());
        return error;
    }
}
