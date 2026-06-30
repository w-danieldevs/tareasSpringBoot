package com.example.tareas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MessageDTO {


    private boolean success;
    private String mensaje;
    private Object data;
    
}
