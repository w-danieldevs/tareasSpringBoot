package com.example.tareas.dto;

import com.example.tareas.model.EstadoPrioridad;
import com.example.tareas.model.EstadoTarea;

import lombok.Data;

@Data
public class TareaRequest {

    private String titulo;
    private String descripcion;
    private EstadoTarea estadoTarea;
    private EstadoPrioridad estadoPrioridad;
    
}
