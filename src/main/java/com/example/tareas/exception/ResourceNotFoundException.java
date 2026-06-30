package com.example.tareas.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String mensaje ){
        super(mensaje);
    }
    
}
