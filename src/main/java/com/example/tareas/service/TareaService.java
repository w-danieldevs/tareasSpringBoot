package com.example.tareas.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.tareas.dto.MessageDTO;
import com.example.tareas.dto.TareaDTO;
import com.example.tareas.dto.TareaRequest;
import com.example.tareas.exception.DuplicateResourceException;
import com.example.tareas.exception.ResourceNotFoundException;
import com.example.tareas.model.EstadoPrioridad;
import com.example.tareas.model.EstadoTarea;
import com.example.tareas.model.TareaEntity;
import com.example.tareas.repository.TareaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TareaService {

    private final TareaRepository tareaRepository;

    public MessageDTO createTarea(TareaRequest request) {

    Optional<TareaEntity> tareaFound = tareaRepository.findByTitulo(request.getTitulo());

    if (tareaFound.isPresent()) {
        throw new DuplicateResourceException("Ya existe una tarea con ese título.");
    }

    TareaEntity tarea = new TareaEntity();
    tarea.setTitulo(request.getTitulo());
    tarea.setDescripcion(request.getDescripcion());
    tarea.setEstado(request.getEstadoTarea());
    tarea.setEstadoP(request.getEstadoPrioridad());

    tareaRepository.save(tarea);

    return new MessageDTO(
            true,
            "Tarea creada correctamente.",
            tarea
    );
}

public List<TareaDTO> getTarea(){
    List<TareaDTO> listTarea = new ArrayList<>();
    List<TareaEntity> tareaFound = tareaRepository.findAll();

    for(TareaEntity tarea : tareaFound){

        TareaDTO tareaNew = new TareaDTO();
        tareaNew.setId(tarea.getId());
        tareaNew.setTitulo(tarea.getTitulo());
        tareaNew.setDescripcion(tarea.getDescripcion());
        tareaNew.setEstadoTarea(tarea.getEstado());
        tareaNew.setEstadoPrioridad(tarea.getEstadoP());
        tareaNew.setFechaCreacion(tarea.getFechaCreacion());
        tareaNew.setFechaActualizacion(tarea.getFechaActualizacion());
        listTarea.add(tareaNew);
    } 
    return listTarea;
}

public MessageDTO deleteTarea (Long id){
    Optional<TareaEntity> tareaFound =tareaRepository.findById(id);

    if (tareaFound.isEmpty()) {
        throw new ResourceNotFoundException("");
    }

   tareaRepository.delete(tareaFound.get());
   return new MessageDTO(true, "tarea eliminada exisamente", tareaFound);


}

public TareaDTO getTareaById(Long id){

    TareaEntity tarea = tareaRepository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("No existe la tarea"));

    TareaDTO dto = new TareaDTO();

    dto.setId(tarea.getId());
    dto.setTitulo(tarea.getTitulo());
    dto.setDescripcion(tarea.getDescripcion());
    dto.setEstadoTarea(tarea.getEstado());
    dto.setEstadoPrioridad(tarea.getEstadoP());
    dto.setFechaCreacion(tarea.getFechaCreacion());
    dto.setFechaActualizacion(tarea.getFechaActualizacion());

    return dto;
}

public MessageDTO updateTarea(Long id, TareaRequest request){

    TareaEntity tarea = tareaRepository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("No existe la tarea"));

    tarea.setTitulo(request.getTitulo());
    tarea.setDescripcion(request.getDescripcion());
    tarea.setEstado(request.getEstadoTarea());
    tarea.setEstadoP(request.getEstadoPrioridad());

    tareaRepository.save(tarea);

    return new MessageDTO(
            true,
            "Tarea actualizada correctamente",
            tarea);
}

public List<TareaDTO> filtrarEstado(EstadoTarea estado){

    List<TareaEntity> tareas =
            tareaRepository.findByEstado(estado);

    List<TareaDTO> lista = new ArrayList<>();

    for(TareaEntity tarea : tareas){

        TareaDTO dto = new TareaDTO();

        dto.setId(tarea.getId());
        dto.setTitulo(tarea.getTitulo());
        dto.setDescripcion(tarea.getDescripcion());
        dto.setEstadoTarea(tarea.getEstado());
        dto.setEstadoPrioridad(tarea.getEstadoP());

        lista.add(dto);
    }

    return lista;
}

public List<TareaDTO> filtrarPrioridad(EstadoPrioridad prioridad){

    List<TareaEntity> tareas =
            tareaRepository.findByEstadoP(prioridad);

    List<TareaDTO> lista = new ArrayList<>();

    for(TareaEntity tarea : tareas){

        TareaDTO dto = new TareaDTO();

        dto.setId(tarea.getId());
        dto.setTitulo(tarea.getTitulo());
        dto.setDescripcion(tarea.getDescripcion());
        dto.setEstadoTarea(tarea.getEstado());
        dto.setEstadoPrioridad(tarea.getEstadoP());

        lista.add(dto);
    }

    return lista;
}

public List<TareaDTO> buscarTitulo(String titulo){

    List<TareaEntity> tareas =
            tareaRepository.findByTituloContainingIgnoreCase(titulo);

    List<TareaDTO> lista = new ArrayList<>();

    for(TareaEntity tarea : tareas){

        TareaDTO dto = new TareaDTO();

        dto.setId(tarea.getId());
        dto.setTitulo(tarea.getTitulo());
        dto.setDescripcion(tarea.getDescripcion());
        dto.setEstadoTarea(tarea.getEstado());
        dto.setEstadoPrioridad(tarea.getEstadoP());

        lista.add(dto);
    }

    return lista;
}

public MessageDTO cambiarEstado(Long id, EstadoTarea estado){

    TareaEntity tarea = tareaRepository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("La tarea no existe"));

    tarea.setEstado(estado);

    tareaRepository.save(tarea);

    return new MessageDTO(
            true,
            "Estado actualizado correctamente",
            tarea
    );
}




}
