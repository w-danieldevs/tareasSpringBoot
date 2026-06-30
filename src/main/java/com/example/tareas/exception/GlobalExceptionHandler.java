package com.example.tareas.exception;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Object> handleResourceNotFound(ResourceNotFoundException ex){

        Map<String, Object> body = new LinkedHashMap<>();

        body.put("success", false);
        body.put("mensaje", ex.getMessage());
        body.put("fecha", LocalDateTime.now());

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<Object> handleDuplicateResource(DuplicateResourceException ex){

        Map<String, Object> body = new LinkedHashMap<>();

        body.put("success", false);
        body.put("mensaje", ex.getMessage());
        body.put("fecha", LocalDateTime.now());

        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneralException(Exception ex){

        Map<String, Object> body = new LinkedHashMap<>();

        body.put("success", false);
        body.put("mensaje", "Ocurrió un error interno.");
        body.put("detalle", ex.getMessage());
        body.put("fecha", LocalDateTime.now());

        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}