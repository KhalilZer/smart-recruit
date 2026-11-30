package com.jobipro.smartrecruitbe.shared.exceptions;

import com.jobipro.smartrecruitbe.shared.ResourcesAlreadyExists;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class ExceptionHand {

    @ExceptionHandler(ResourcesAlreadyExists.class)
    public ResponseEntity<String> handleResourceAlreadyExists(ResourcesAlreadyExists ex){
        return ResponseEntity.status(400).body("Error : " + ex.getMessage());
    }
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<String> handleResponseStatus(ResourcesAlreadyExists ex){
        return ResponseEntity.status(400).body("Error : " + ex.getMessage());
    }

}
