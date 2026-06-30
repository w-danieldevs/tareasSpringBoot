package com.example.tareas.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.tareas.dto.MessageDTO;
import com.example.tareas.dto.TareaDTO;
import com.example.tareas.dto.TareaRequest;
import com.example.tareas.model.EstadoPrioridad;
import com.example.tareas.model.EstadoTarea;
import com.example.tareas.service.TareaService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/api/tareas")
@RequiredArgsConstructor
public class TareaController {

    private final TareaService tareaService;

    @GetMapping
    public List<TareaDTO> listar(){

        return tareaService.getTarea();
    }

    @GetMapping("/{id}")
    public TareaDTO buscar(@PathVariable Long id){

        return tareaService.getTareaById(id);
    }

    @PostMapping
    public MessageDTO crear(@RequestBody TareaRequest request){

        return tareaService.createTarea(request);
    }

    @PutMapping("/{id}")
    public MessageDTO actualizar(
            @PathVariable Long id,
            @RequestBody TareaRequest request){

        return tareaService.updateTarea(id, request);
    }

    @PatchMapping("/{id}/estado")
    public MessageDTO cambiarEstado(
            @PathVariable Long id,
            @RequestParam EstadoTarea estado){

        return tareaService.cambiarEstado(id, estado);
    }

    @DeleteMapping("/{id}")
    public MessageDTO eliminar(@PathVariable Long id){

        return tareaService.deleteTarea(id);
    }

    @GetMapping("/filtrar/estado")
    public List<TareaDTO> estado(
            @RequestParam EstadoTarea estado){

        return tareaService.filtrarEstado(estado);
    }

    @GetMapping("/filtrar/prioridad")
    public List<TareaDTO> prioridad(
            @RequestParam EstadoPrioridad prioridad){

        return tareaService.filtrarPrioridad(prioridad);
    }

    @GetMapping("/buscar")
    public List<TareaDTO> buscarTitulo(
            @RequestParam String q){

        return tareaService.buscarTitulo(q);
    }

}
