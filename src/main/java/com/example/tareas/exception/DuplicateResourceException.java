package com.example.tareas.exception;

public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException (String mensaje){
        super(mensaje);
    }
    
}
