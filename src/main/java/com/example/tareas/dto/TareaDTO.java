package com.example.tareas.dto;

import java.time.LocalDateTime;

import com.example.tareas.model.EstadoPrioridad;
import com.example.tareas.model.EstadoTarea;

import lombok.Data;

@Data
public class TareaDTO {

    private long id;
    private String titulo;
    private String descripcion;
    private EstadoTarea estadoTarea;
    private EstadoPrioridad estadoPrioridad;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
    
    
}
